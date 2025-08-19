package net.yiran.wireless_workbench.core.mixins;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import se.mickelus.tetra.blocks.workbench.WorkbenchContainer;
import se.mickelus.tetra.blocks.workbench.WorkbenchTile;

@Mixin(WorkbenchContainer.class)
public class WorkbenchContainerMixin {

    @Shadow @Final private WorkbenchTile workbench;

    @Inject(method = "stillValid", at = @At(value = "HEAD"),cancellable = true)
    public void stillValid(Player player, CallbackInfoReturnable<Boolean> cir) {
        var p = this.workbench.getBlockPos();
        var l = this.workbench.getLevel();
        if (l != null) {
            cir.setReturnValue(l.isLoaded(p));
        }
    }
}
