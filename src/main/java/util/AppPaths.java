/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.File;

/**
 *
 * @author davin
 */
 public class AppPaths {
    public static final String DATA_DIR = "data";
    public static final String CSV_FILE = DATA_DIR + File.separator + "items.csv";
    public static final String JSON_FILE = DATA_DIR + File.separator + "items.json";
    public static final String XML_FILE = DATA_DIR + File.separator + "items.xml";

    public static void crearCarpetaData() {
        File carpeta = new File(DATA_DIR);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
    }
}
    

