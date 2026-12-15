package com.workshopcraft.muchmorestorage.block;

import com.workshopcraft.muchmorestorage.item.SakksakkItem;
import com.workshopcraft.muchmorestorage.menu.SakksakkMenu;
import com.workshopcraft.muchmorestorage.registry.ModContent;
import net.minecraft.core.NonNullList;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
//? if >=1.20.5
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.state.BlockState;
//? if >=1.21.6 {
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
//?}
import org.jspecify.annotations.Nullable;

// a cupboard block entity cut down to one row, the contents go to the client so open cubes can show them
public class KubhalaBlockEntity extends CupboardBlockEntity {
    private @Nullable Component boxName;

    public KubhalaBlockEntity(BlockPos pos, BlockState state) {
        super(ModContent.KUBHALA_BE, pos, state, 9);
    }

    @Override
    protected boolean assembled() {
        return getBlockState().getBlock() instanceof KubhalaBlock && getBlockState().getValue(KubhalaBlock.ASSEMBLED);
    }

    public Insert insert() {
        return getBlockState().getBlock() instanceof KubhalaBlock ? getBlockState().getValue(KubhalaBlock.INSERT) : Insert.NONE;
    }

    @Override
    public int getContainerSize() { return 9; }

    // the colour of a fitted SAKKSÄKK, its items are this cube's items
    public String box() { return box.isEmpty() ? "white" : box; }

    public void fillBox(String colour, NonNullList<ItemStack> contents, @Nullable Component name) {
        box = colour;
        boxName = name;
        for (int i = 0; i < getContainerSize(); i++) setItem(i, i < contents.size() ? contents.get(i) : ItemStack.EMPTY);
        setChanged();
    }

    // the fitted box as an item, holding what the cube held
    public ItemStack boxItem() {
        NonNullList<ItemStack> list = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        for (int i = 0; i < getContainerSize(); i++) list.set(i, getItem(i).copy());
        ItemStack out = SakksakkItem.of(box(), list);
        if (boxName != null) SakksakkItem.setCustomName(out, boxName);
        return out;
    }

    public ItemStack takeBox() {
        ItemStack out = boxItem();
        clearContent();
        box = "";
        boxName = null;
        setChanged();
        return out;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return super.canPlaceItem(slot, stack) && (insert() != Insert.BOX || SakksakkItem.fits(stack));
    }

    @Override
    protected boolean ownsMenu(AbstractContainerMenu menu) {
        return super.ownsMenu(menu) || menu instanceof SakksakkMenu m && m.box == this;
    }

    //? if >=1.21.5 {
    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        // a fitted box drops with its contents inside
        if (insert() != Insert.BOX) super.preRemoveSideEffects(pos, state);
    }
    //?}

    @Override
    public boolean stillValid(Player player) { return KubhalaBlock.openable(getBlockState()) && super.stillValid(player); }

    @Override
    protected void sound(SoundEvent event) {
        if (insert().closes()) super.sound(event);
        else if (insert() == Insert.BOX && event == SoundEvents.BARREL_OPEN)
            //? if >=26.4 {
            /*SoundEvents.WOOL.placeSound().ifPresent(s -> super.sound(s.value()));*/
            //?} else
            super.sound(SoundEvents.WOOL_PLACE);
    }

    @Override
    protected Component getDefaultName() {
        if (insert() == Insert.BOX) return boxName != null ? boxName : Component.translatable("item.muchmorestorage." + box() + "_sakksakk");
        return Component.translatable("container.muchmorestorage.kubhala");
    }

    //? if >=1.21.6 {
    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        boxName = parseCustomNameSafe(input, "BoxName");
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.storeNullable("BoxName", ComponentSerialization.CODEC, boxName);
    }
    //?} else if >=1.20.5 {
    /*@Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        boxName = tag.contains("BoxName", 8) ? parseCustomNameSafe(tag.getString("BoxName"), registries) : null;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (boxName != null) tag.putString("BoxName", Component.Serializer.toJson(boxName, registries));
    }
    *///?} else {
    /*@Override
    public void load(CompoundTag tag) {
        super.load(tag);
        boxName = tag.contains("BoxName", 8) ? Component.Serializer.fromJson(tag.getString("BoxName")) : null;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        if (boxName != null) tag.putString("BoxName", Component.Serializer.toJson(boxName));
    }
    *///?}

    @Override
    public void setChanged() {
        super.setChanged();
        if (level != null && !level.isClientSide()) level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
    }

    @Override
    //? if >=1.20.5 {
    public CompoundTag getUpdateTag(/*? if >=26.4 {*//*net.minecraft.core.HolderGetter.Provider*//*?} else {*/HolderLookup.Provider/*?}*/ registries) {
        return saveWithoutMetadata(registries);
    }
    //?} else {
    /*public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }
    *///?}

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        if (insert() == Insert.BOX) return new SakksakkMenu(id, inventory, this);
        return new ChestMenu(MenuType.GENERIC_9x1, id, inventory, this, 1);
    }
}
