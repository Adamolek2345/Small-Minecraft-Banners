package com.example.shortwallbanners.mixin;

import com.example.shortwallbanners.ShortWallBanners;
import com.example.shortwallbanners.ShortenableFlag;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.render.block.entity.model.BannerFlagBlockModel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerBlockEntityRenderer.class)
public abstract class BannerBlockEntityRendererMixin {
	@Shadow
	@Final
	private BannerFlagBlockModel wallFlagModel;

	// Only the wall flag model instance gets shortened. The standing flag model, the item
	// renderer's standing model, and the shield model are separate instances and stay vanilla.
	@Inject(method = "<init>", at = @At("RETURN"))
	private void shortwallbanners$shortenWallFlag(CallbackInfo ci) {
		((ShortenableFlag) (Object) this.wallFlagModel).shortwallbanners$setYScale(ShortWallBanners.WALL_FLAG_Y_SCALE);
	}
}
