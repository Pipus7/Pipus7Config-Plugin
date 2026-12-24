package org.Pipus7.pipus7ConfigPlugin.Methods;

import org.Pipus7.pipus7ConfigPlugin.Pipus7ConfigPlugin;

import java.io.File;
import java.io.IOException;
import java.util.logging.Logger;


public class Pipus7ConfigLib {

    public static void saveConfig(Pipus7ConfigClass theconfig) {



    }

    public static void loadConfig(Pipus7ConfigClass theconfig) throws IOException {

        File Configfile = new File(Pipus7ConfigPlugin.ToConfigfolderpath + "//" + Pipus7ConfigClass.ConfigName + ".yml");
        if (!Configfile.exists()) {
            System.out.println("Config file does not exist! Creating...");
            boolean result = Configfile.createNewFile();
            if (result) {
                System.out.println("Config file has been created!");
                System.out.println("The config file will be filled when you do Pipus7ConfigLib.saveConfig(*yourconfigclass*)");
            }
        }
    }
}
