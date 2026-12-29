package org.Pipus7.pipus7ConfigPlugin;

import org.Pipus7.pipus7ConfigPlugin.Methods.Pipus7ConfigClass;

import java.util.ArrayList;
import java.util.Arrays;

public class PluginConfigPipus7 extends Pipus7ConfigClass {

    public static String ConfigName = "Pipus7Configlib";
    public static ArrayList<String> AllvariablesList = new ArrayList<String>(Arrays.asList(
            "/Variablename.VariableValue",
            "!",
            "teststring",
            "testint",
            "testbool"));


    //Properties
    public static String teststring = "testtest";
    public static int testint = 3;
    public static boolean testbool = true;





}

