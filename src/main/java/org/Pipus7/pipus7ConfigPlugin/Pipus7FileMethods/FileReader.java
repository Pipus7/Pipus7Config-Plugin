package org.Pipus7.pipus7ConfigPlugin.Pipus7FileMethods;

import org.Pipus7.pipus7ConfigPlugin.Pipus7ConfigPlugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class FileReader {



    public static void readFile(String configName, Class config) {
        try {
            File Configfile = new File(Pipus7ConfigPlugin.ToConfigfolderpath + "//" + configName + ".yml");
            if (!Configfile.exists()) {
                System.out.println("Config file does not exist! Creating...");
                boolean result = Configfile.createNewFile();
                if (result) {
                    System.out.println("Config file has been created!");
                    System.out.println("The config file will be filled when you run YourConfigClass.saveConfig()");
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
    }

