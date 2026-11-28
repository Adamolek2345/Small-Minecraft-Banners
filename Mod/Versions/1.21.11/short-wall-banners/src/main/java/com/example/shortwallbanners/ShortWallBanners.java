package com.example.shortwallbanners;

public final class ShortWallBanners {
	/**
	 * Vertical scale of the wall banner's flag.
	 * Vanilla flag = 40 model units * (2/3) / 16 = ~1.67 blocks tall, so 0.6 => exactly 1.0 block.
	 * Tweak to taste (e.g. 0.5 for a shorter flag).
	 */
	public static final float WALL_FLAG_Y_SCALE = 0.6F;

	private ShortWallBanners() {
	}
}
