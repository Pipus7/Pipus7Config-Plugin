package org.Pipus7.pipus7ConfigPlugin.Pipus7FileMethods;

import org.Pipus7.pipus7ConfigPlugin.Pipus7ConfigPlugin;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class FileSaver {

    public static void saveFile(ArrayList<String> AllvariablesList, Class config, String configName) {
        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(Pipus7ConfigPlugin.ToConfigfolderpath + "//" + configName + ".yml"));

            Object UnknownValue = true;
            for (String variablename : AllvariablesList) {

                char[] charvariable = variablename.toCharArray();





                if (charvariable[0] == '/') {
                    bw.write("//" + variablename);
                    bw.newLine();
                    continue;

                } else if (charvariable[1] == '!') {

                    bw.newLine();
                    continue;


                }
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

                        bw.write(variablename + ".Boolean." + true + ".");
                        bw.newLine();

                    } else {

                        bw.write(variablename + ".Boolean." + "false" + ".");
                        bw.newLine();

                    }

                } else if (UnknownValue instanceof Integer) {


                    bw.write(variablename + ".Integer." + UnknownValue);
                    bw.newLine();


                }
            }
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Config file has been saved!");
    }
}



