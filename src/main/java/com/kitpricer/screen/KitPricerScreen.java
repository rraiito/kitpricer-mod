package com.kitpricer.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.client.MinecraftClient;
import com.kitpricer.pricing.PriceCalculator;

public class KitPricerScreen extends Screen {
    private double totalPrice = 0;
    
    public KitPricerScreen() {
        super(Text.literal("Kit Pricer - 10b10t"));
    }
    
    @Override
    protected void init() {
        super.init();
        calculateTotalPrice();
    }
    
    private void calculateTotalPrice() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;
        
        totalPrice = 0;
        
        // Inventory'deki tüm itemleri kontrol et
        for (ItemStack itemStack : client.player.getInventory().main) {
            if (!itemStack.isEmpty()) {
                totalPrice += PriceCalculator.calculatePrice(itemStack);
            }
        }
        
        // Armor'u da kontrol et
        for (ItemStack itemStack : client.player.getInventory().armor) {
            if (!itemStack.isEmpty()) {
                totalPrice += PriceCalculator.calculatePrice(itemStack);
            }
        }
        
        // Offhand'ı kontrol et
        ItemStack offhand = client.player.getInventory().offHand.get(0);
        if (!offhand.isEmpty()) {
            totalPrice += PriceCalculator.calculatePrice(offhand);
        }
    }
    
    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        
        // Arka plan (yarı şeffaf)
        context.fill(this.width / 2 - 150, this.height / 2 - 80, 
                    this.width / 2 + 150, this.height / 2 + 80, 
                    0xAA000000);
        
        // Başlık
        String title = "§l§6KIT DEĞERİ";
        int titleWidth = this.textRenderer.getWidth(title);
        context.drawText(this.textRenderer, Text.literal(title), 
                        this.width / 2 - titleWidth / 2, this.height / 2 - 60, 
                        0xFFFFFF, false);
        
        // Toplam fiyat
        String priceText = String.format("§l§e%.2f TL", totalPrice);
        int priceWidth = this.textRenderer.getWidth(priceText);
        context.drawText(this.textRenderer, Text.literal(priceText), 
                        this.width / 2 - priceWidth / 2, this.height / 2 - 20, 
                        0x55FF55, false);
        
        // Kapatma talimatı
        String closeText = "§7ESC tuşu ile kapat";
        int closeWidth = this.textRenderer.getWidth(closeText);
        context.drawText(this.textRenderer, Text.literal(closeText), 
                        this.width / 2 - closeWidth / 2, this.height / 2 + 50, 
                        0xAAAAAA, false);
        
        super.render(context, mouseX, mouseY, delta);
    }
    
    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }
    
    @Override
    public boolean shouldPauseGame() {
        return false;
    }
}
