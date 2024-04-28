package me.malajis.blunderprevent;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;

import java.util.Objects;

public class DropListener implements Listener {
    //玩家丢弃物品时触发事件
    @EventHandler
    public void onDrop(PlayerDropItemEvent event){
        //获取触发者
        Player p = event.getPlayer();
        //检查丢出的物品是否为主手物品
        if(event.getItemDrop().getItemStack().isSimilar(p.getInventory().getItemInMainHand()) || p.getInventory().getItemInMainHand().getType()==Material.AIR){
            event.setCancelled(true);
            p.sendMessage(Objects.requireNonNull(Main.onEnable.getConfig().getString("Message.droptip")).replace("&","§"));
        }
    }
}