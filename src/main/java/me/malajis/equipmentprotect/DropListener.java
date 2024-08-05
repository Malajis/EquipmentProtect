package me.malajis.equipmentprotect;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Objects;

public class DropListener implements Listener {
    boolean isopen;
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        //背包中进行操作时返回true
        isopen = true;
    }
    @EventHandler
    public void onCloseInventory(InventoryCloseEvent event){
        //关闭背包后返回false
        isopen = false;
    }

    //玩家丢弃物品时触发事件
    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if (Main.onEnable.getConfig().getBoolean("Config.DropListener")) {
            //获取触发者
            Player p = event.getPlayer();
            //打开了背包则结束
            if (isopen) {
                return;
            }
            //检测丢出是否带有附魔
            ItemMeta itemMeta = event.getItemDrop().getItemStack().getItemMeta();
            if (itemMeta != null && itemMeta.hasEnchants()) {
                //取消事件并发送提示
                event.setCancelled(true);
                p.sendMessage(Objects.requireNonNull(Main.onEnable.getConfig().getString("Message.droptip")).replace("&", "§"));
            }
        }
    }
}
