package org.Pipus7.pipus7ConfigPlugin.Methods;

import org.Pipus7.pipus7ConfigPlugin.Pipus7ConfigPlugin;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Pipus7ConfigClass {

    static ArrayList<String> AllvariablesList = new ArrayList<>();


    public static void loadConfig(Class config, String configName) {
        try {
            File Configfile = new File(Pipus7ConfigPlugin.ToConfigfolderpath + "//" + configName + ".yml");
            if (!Configfile.exists()) {
                System.out.println("Config file does not exist! Creating...");
                boolean result = Configfile.createNewFile();
                if (result) {
                    System.out.println("Config file has been created!");
                    System.out.println("The config file will be filled when you d");
                }
            }
            try(Scanner scan = new Scanner(Configfile)) {
                while (scan.hasNextLine()) {
                    String line = scan.nextLine();
                    enum scanningtype {
                        VARIABLESEARCHING,
                        TYPESEARCHING,
                        VALUESEARCHING
                    }
                    StringBuilder fillingString = new StringBuilder();
                    String variablename = "";
                    String variabletype = "";
                    String variablevalue = "";

                    scanningtype scanningtypevar = scanningtype.VARIABLESEARCHING;

                    for (char ch : line.toCharArray()) {
                        if (ch == '.') {
                            if (scanningtypevar == scanningtype.VARIABLESEARCHING) {
                                variablename = fillingString.toString();
                                fillingString = new StringBuilder();
                                scanningtypevar = scanningtype.TYPESEARCHING;
                            } else if (scanningtypevar == scanningtype.TYPESEARCHING) {
                                variabletype = fillingString.toString();
                                fillingString = new StringBuilder();
                                scanningtypevar = scanningtype.VALUESEARCHING;
                            } else {
                                variablevalue = fillingString.toString();
                                fillingString = new StringBuilder();
                                scanningtypevar = scanningtype.VARIABLESEARCHING;
                            }
                        }


                        if (ch != '.') {
                            fillingString.append(ch);
                        }
                    }

                    Object UnknownValue = null;
                    try {
                        var UnknownVariable = config.getField(variablename);
                        UnknownVariable.set(variablename, variablevalue);
                    } catch (NoSuchFieldException | IllegalAccessException e) {

                        e.printStackTrace();
                    }

                    System.out.println("Read line: " + variablename + ", " + variabletype + ", " + variablevalue);
                }



            } catch (FileNotFoundException e) {
                e.printStackTrace();

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }











    public static void saveConfig(Class config, ArrayList<String> AllvariablesList, String configName) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(Pipus7ConfigPlugin.ToConfigfolderpath + "//" + configName + ".yml"));

            Object UnknownValue = true;
            for (String variablename : AllvariablesList) {
                try {
                    var UnknownVariable = config.getField(variablename);
                    UnknownValue = UnknownVariable.get(null);
                } catch (NoSuchFieldException | IllegalAccessException e) {

                    e.printStackTrace();
                }

                if (UnknownValue instanceof String) {
                    bw.write(variablename + ".String." + UnknownValue + ".");
                    bw.newLine();
                } else if (UnknownValue instanceof Boolean) {
                    if (((Boolean) UnknownValue).booleanValue()) {
                        bw.write(variablename + ".Boolean." + "true" + ".");
                        bw.newLine();
                    } else {
                        bw.write(variablename + ".Boolean." + "false" + ".");
                        bw.newLine();
                    }

                }
            }
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Config file has been saved!");
    }
}
