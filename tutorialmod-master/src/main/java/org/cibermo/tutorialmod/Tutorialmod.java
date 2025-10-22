package org.cibermo.tutorialmod;

import net.fabricmc.api.ModInitializer;
import org.cibermo.tutorialmod.item.ModItems;

public class Tutorialmod implements ModInitializer {
    public static final String MOD_ID = "tutorialmod";
    @Override
    public void onInitialize() {
        ModItems.initialize();
    }
}
