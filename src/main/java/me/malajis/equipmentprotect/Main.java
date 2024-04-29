package me.malajis.equipmentprotect;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class Main extends JavaPlugin {
    static Main onEnable;
    @Override
    public void onEnable() {
        String reset = "\u001B[0m";
        String yellow = "\u001B[33m";
        //启动文本
        System.out.println(yellow+"EquipmentProtect 已经成功加载至服务器"+reset);
        //注册监听事件类
        Bukkit.getPluginManager().registerEvents(new DropListener(),this);
        Bukkit.getPluginManager().registerEvents(new BreakListener(),this);
        Bukkit.getPluginManager().registerEvents(new ArmorListener(),this);
        //注册命令类
        Objects.requireNonNull(Bukkit.getPluginCommand("epreload")).setExecutor(new Command());
        //生成配置文件
        saveDefaultConfig();
        onEnable=this;
    }
    @Override
    public void onDisable() {
        String reset = "\u001B[0m";
        String yellow = "\u001B[33m";
        //关闭文本
        System.out.println(yellow+"EquipmentProtect 已经成功从服务器中卸载"+reset);
    }
}