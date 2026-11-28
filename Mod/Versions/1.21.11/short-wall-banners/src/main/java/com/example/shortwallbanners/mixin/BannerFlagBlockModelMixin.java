package com.example.shortwallbanners.mixin;

import com.example.shortwallbanners.ShortenableFlag;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.block.entity.model.BannerFlagBlockModel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerFlagBlockModel.class)
public abstract class BannerFlagBlockModelMixin implements ShortenableFlag {
	@Shadow
	@Final
	private ModelPart flag;

	@Unique
	private float shortwallbanners$yScale = 1.0F;

	@Override
	public void shortwallbanners$setYScale(float scale) {
		this.shortwallbanners$yScale = scale;
	}

	// Runs after the vanilla sway animation (and any transform reset), so the scale sticks.
	// The flag's pivot is its top edge, so the banner shrinks upward toward the bar.
	@Inject(method = "setAngles(Ljava/lang/Float;)V", at = @At("RETURN"))
	private void shortwallbanners$applyScale(Float swing, CallbackInfo ci) {
		this.flag.yScale = this.shortwallbanners$yScale;
	}
}
