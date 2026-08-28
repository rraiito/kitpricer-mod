package com.kitpricer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import com.kitpricer.screen.KitPricerScreen;

public class KitPricerMod implements ClientModInitializer {
    public static final String MOD_ID = "kitpricer";
    
    private static KeyBinding openKeyBinding;
    
    @Override
    public void onInitializeClient() {
        // K tuşu (GLFW key code: 75)
        openKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kitpricer.open",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            "category.kitpricer"
        ));
        
        // Her tick'te key binding'i kontrol et
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKeyBinding.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new KitPricerScreen());
                }
            }
        });
    }
}
