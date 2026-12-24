package org.Pipus7.pipus7ConfigPlugin;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.net.URISyntaxException;

public final class Pipus7ConfigPlugin extends JavaPlugin {

    public static String jarFilepath;
    public static String PluginName = "Pipus7ConfigPlugin-1.0-SNAPSHOT.jar";
    public static String ToConfigfolderpath;

    @Override
    public void onEnable() {


        System.out.println("Pipus7ConfigPlugin enabled");

        try {


            jarFilepath = Pipus7ConfigPlugin.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
            String newFilepath = Pipus7ConfigPlugin.jarFilepath.substring(0, Pipus7ConfigPlugin.PluginName.length() - 11);
            File checkfolder = new File(newFilepath + "AllPluginConfigs");


            ToConfigfolderpath = checkfolder.getAbsolutePath();

            if (!checkfolder.exists()) {
                System.out.println("AllConfigsFolder is not existing, creating a new one");
                 boolean MadeDirectory = checkfolder.mkdir();
                 if (MadeDirectory) {
                     System.out.println("AllConfigsFolder has been created");
                 }
            }

        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        PluginConfigPipus7.loadConfig(PluginConfigPipus7.class, PluginConfigPipus7.ConfigName);

        // Plugin startup logic
    }

    @Override
    public void onDisable() {

        PluginConfigPipus7.saveConfig(PluginConfigPipus7.class, PluginConfigPipus7.AllvariablesList, PluginConfigPipus7.ConfigName);
        // Plugin shutdown logic
    }
}
