package com.kitpricer.pricing;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;

public class PriceCalculator {
    
    public static double calculatePrice(ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return 0;
        }
        
        double basePrice = getBasePrice(itemStack);
        double enchantmentBonus = getEnchantmentBonus(itemStack);
        double durabilityMultiplier = getDurabilityMultiplier(itemStack);
        double stackBonus = getStackBonus(itemStack);
        
        return (basePrice + enchantmentBonus) * durabilityMultiplier + stackBonus;
    }
    
    private static double getBasePrice(ItemStack itemStack) {
        // Silahlar
        if (itemStack.isOf(Items.NETHERITE_SWORD)) return 20.0;
        if (itemStack.isOf(Items.DIAMOND_SWORD)) return 8.0;
        if (itemStack.isOf(Items.IRON_SWORD)) return 2.5;
        if (itemStack.isOf(Items.GOLD_SWORD)) return 1.0;
        
        // Netherite Armor
        if (itemStack.isOf(Items.NETHERITE_HELMET)) return 15.0;
        if (itemStack.isOf(Items.NETHERITE_CHESTPLATE)) return 18.0;
        if (itemStack.isOf(Items.NETHERITE_LEGGINGS)) return 17.0;
        if (itemStack.isOf(Items.NETHERITE_BOOTS)) return 15.0;
        
        // Diamond Armor
        if (itemStack.isOf(Items.DIAMOND_HELMET)) return 6.0;
        if (itemStack.isOf(Items.DIAMOND_CHESTPLATE)) return 7.5;
        if (itemStack.isOf(Items.DIAMOND_LEGGINGS)) return 7.0;
        if (itemStack.isOf(Items.DIAMOND_BOOTS)) return 6.0;
        
        // Iron Armor
        if (itemStack.isOf(Items.IRON_HELMET)) return 2.0;
        if (itemStack.isOf(Items.IRON_CHESTPLATE)) return 2.5;
        if (itemStack.isOf(Items.IRON_LEGGINGS)) return 2.5;
        if (itemStack.isOf(Items.IRON_BOOTS)) return 2.0;
        
        // Oklar ve Yaylar
        if (itemStack.isOf(Items.BOW)) return 5.0;
        if (itemStack.isOf(Items.CROSSBOW)) return 7.0;
        if (itemStack.isOf(Items.ARROW)) return 0.05;
        
        // Kalkan
        if (itemStack.isOf(Items.SHIELD)) return 4.0;
        
        // Yemekler
        if (itemStack.isOf(Items.COOKED_BEEF)) return 0.5;
        if (itemStack.isOf(Items.COOKED_PORKCHOP)) return 0.5;
        if (itemStack.isOf(Items.COOKED_CHICKEN)) return 0.3;
        if (itemStack.isOf(Items.COOKED_MUTTON)) return 0.3;
        if (itemStack.isOf(Items.GOLDEN_APPLE)) return 2.0;
        if (itemStack.isOf(Items.ENCHANTED_GOLDEN_APPLE)) return 50.0;
        if (itemStack.isOf(Items.BREAD)) return 0.2;
        
        // Potions
        if (itemStack.isOf(Items.POTION) || itemStack.isOf(Items.SPLASH_POTION) || 
            itemStack.isOf(Items.LINGERING_POTION)) {
            return getPotionPrice(itemStack);
        }
        
        // Bloklar ve Materyaller
        if (itemStack.isOf(Items.COBBLESTONE)) return 0.01;
        if (itemStack.isOf(Items.DIRT)) return 0.01;
        if (itemStack.isOf(Items.OBSIDIAN)) return 1.0;
        if (itemStack.isOf(Items.NETHERITE_INGOT)) return 5.0;
        if (itemStack.isOf(Items.DIAMOND)) return 3.0;
        if (itemStack.isOf(Items.IRON_INGOT)) return 0.5;
        if (itemStack.isOf(Items.GOLD_INGOT)) return 0.3;
        
        // Başka itemler - genel fiyatlandırma
        return 0.1;
    }
    
    private static double getPotionPrice(ItemStack itemStack) {
        // Strength potion
        if (itemStack.toString().contains("strength")) return 3.0;
        // Speed potion
        if (itemStack.toString().contains("speed")) return 2.0;
        // Regeneration
        if (itemStack.toString().contains("regeneration")) return 3.5;
        // Fire resistance
        if (itemStack.toString().contains("fire_resistance")) return 2.5;
        // Healing
        if (itemStack.toString().contains("healing")) return 2.0;
        
        return 1.0;
    }
    
    private static double getEnchantmentBonus(ItemStack itemStack) {
        if (!itemStack.hasEnchantments()) {
            return 0;
        }
        
        NbtCompound nbt = itemStack.getEnchantments();
        if (nbt == null || nbt.isEmpty()) {
            return 0;
        }
        
        double bonus = 0;
        int enchantmentCount = 0;
        
        // Enchantment sayısını ve seviyesini kontrol et
        // Yaklaşık değer: her enchantment +0.5 TL, seviye başına +0.2 TL
        for (String key : nbt.getKeys()) {
            enchantmentCount++;
        }
        
        bonus = enchantmentCount * 0.5;
        return bonus;
    }
    
    private static double getDurabilityMultiplier(ItemStack itemStack) {
        if (!itemStack.isDamageable()) {
            return 1.0;
        }
        
        int maxDamage = itemStack.getMaxDamage();
        int currentDamage = itemStack.getDamage();
        
        if (maxDamage <= 0) {
            return 1.0;
        }
        
        double durabilityPercent = (double) (maxDamage - currentDamage) / maxDamage;
        
        // Durability'ye göre fiyat azalır
        // %100 sağlıklı: 1.0x
        // %50 sağlıklı: 0.5x
        // %0 sağlıklı: 0.1x (atık)
        return Math.max(0.1, durabilityPercent);
    }
    
    private static double getStackBonus(ItemStack itemStack) {
        // Stack count bonus (yemek gibi şeyler için)
        int count = itemStack.getCount();
        if (count <= 1) {
            return 0;
        }
        
        double basePrice = getBasePrice(itemStack);
        // Stack sayısı için bonus hesapla ama base price'ın %50'sinden fazla verme
        return Math.min(basePrice * 0.5, (count - 1) * 0.05);
    }
}
