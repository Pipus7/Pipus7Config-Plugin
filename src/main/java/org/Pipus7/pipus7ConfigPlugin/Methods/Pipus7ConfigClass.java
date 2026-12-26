package org.Pipus7.pipus7ConfigPlugin.Methods;

import org.Pipus7.pipus7ConfigPlugin.Pipus7ConfigPlugin;
import org.Pipus7.pipus7ConfigPlugin.Pipus7FileMethods.FileReader;
import org.Pipus7.pipus7ConfigPlugin.Pipus7FileMethods.FileSaver;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Pipus7ConfigClass {

    static ArrayList<String> AllvariablesList = new ArrayList<>();


    public static void loadConfig(Class config, String configName) {

        FileReader.readFile(configName, config);

    }





    public static void saveConfig(Class config, ArrayList<String> AllvariablesList, String configName) {

        FileSaver.saveFile(AllvariablesList, config, configName);

    }
}
