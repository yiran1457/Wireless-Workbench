package net.yiran.wireless_workbench.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;
import se.mickelus.tetra.blocks.workbench.WorkbenchTile;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class WirelessItem extends Item {
    public static String NBT_KEY = "WirelessInfo";

    public WirelessItem() {
        super(new Properties().stacksTo(1));
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        var player = context.getPlayer();
        if (player == null || !player.isCrouching()) return super.onItemUseFirst(stack, context);

        var level = context.getLevel();
        var pos = context.getClickedPos();
        if (level.getBlockEntity(pos, WorkbenchTile.type.get()).isEmpty()) return super.onItemUseFirst(stack, context);

        var itemNbt = stack.getOrCreateTag();
        CompoundTag tag;
        if (itemNbt.contains(NBT_KEY)) {
            tag = itemNbt.getCompound(NBT_KEY);
        } else {
            tag = new CompoundTag();
            itemNbt.put(NBT_KEY, tag);
        }

        var world = level.dimension().location().toString();
        BlockPos.CODEC.encodeStart(NbtOps.INSTANCE, pos).result().ifPresent(nbt -> {
            tag.put(world, nbt);
        });
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player pPlayer, InteractionHand usedHand) {
        var stack = pPlayer.getItemInHand(usedHand);
        if (!(pPlayer instanceof ServerPlayer player) || stack.getTag() == null || !stack.getTag().contains(NBT_KEY))
            return super.use(level, pPlayer, usedHand);

        var world = level.dimension().location().toString();
        var tag = stack.getTag().getCompound(NBT_KEY);
        if(!tag.contains(world))return super.use(level, pPlayer, usedHand);

        var pPos = BlockPos.CODEC.parse(NbtOps.INSTANCE, tag.get(world)).result();
        if (pPos.isEmpty()) return super.use(level, pPlayer, usedHand);
        var pos = pPos.get();

        var pBlockEntity = level.getBlockEntity(pos, WorkbenchTile.type.get());
        if (pBlockEntity.isEmpty()) return super.use(level, pPlayer, usedHand);
        NetworkHooks.openScreen(player, pBlockEntity.get(), pos);
        return InteractionResultHolder.success(stack);
    }


    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level pLevel, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        //super.appendHoverText(stack, pLevel, tooltipComponents, isAdvanced);
        if(stack.getTag() == null || !stack.getTag().contains(NBT_KEY)) {
            tooltipComponents.add(Component.translatable("wireless.unbinding"));
           return;
        }
        var itemNbt = stack.getTag().getCompound(NBT_KEY);
        List<Component> tooltips = new ArrayList<>();
        tooltips.add(Component.translatable("wireless.binding"));
        var levels = itemNbt.getAllKeys().toArray(new String[0]);
        for(var i =levels.length-1;i>=0; i--) {
            var level = levels[i];
            var blockPos = BlockPos.CODEC.parse(NbtOps.INSTANCE, itemNbt.get(level)).result().get();
            var currentLevelColor = ChatFormatting.DARK_GRAY;
            if(pLevel!=null&&pLevel.dimension().location().toString().equals(level)){
                currentLevelColor = ChatFormatting.WHITE;
            }
            var levelComponent=Component.translatable(level).withStyle(currentLevelColor);
            if(i==0){
                tooltips.add(Component.literal("§8└§r").append(levelComponent));
                tooltips.add(Component.literal("§8     └§7 x: "+blockPos.getX()+", y: "+blockPos.getY()+", z: "+blockPos.getZ()));
            }else {
                tooltips.add(Component.literal("§8├§r").append(levelComponent));
                tooltips.add(Component.literal("§8│└§7 x: "+blockPos.getX()+", y: "+blockPos.getY()+", z: "+blockPos.getZ()));
            }

        }
        tooltipComponents.addAll(1,tooltips);
    }
}
