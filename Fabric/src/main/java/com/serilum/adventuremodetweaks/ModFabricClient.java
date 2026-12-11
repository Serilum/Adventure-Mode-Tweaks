package com.serilum.adventuremodetweaks;

import com.serilum.adventuremodetweaks.util.Reference;
import com.serilum.collective.check.ShouldLoadCheck;
import net.fabricmc.api.ClientModInitializer;

public class ModFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() { 
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		registerEvents();
	}
	
	private void registerEvents() {

	}
}
