package me.wiefferink.areashop.tools;

import me.wiefferink.areashop.AreaShop;
import me.wiefferink.areashop.regions.BuyRegion;
import me.wiefferink.areashop.regions.GeneralRegion;
import me.wiefferink.areashop.regions.RentRegion;

import java.util.HashMap;

public class Analytics {

	private Analytics() {

	}

	/**
	 * Start analytics tracking.
	 *
	 * bStats metrics were removed in the Paper 1.21.1 port (the upstream build
	 * used the bStats 1.1 library from a repository that no longer exists),
	 * so this is now a no-op.
	 */
	public static void start() {
		// No-op: bStats removed in the 1.21.1 port.
	}
}
