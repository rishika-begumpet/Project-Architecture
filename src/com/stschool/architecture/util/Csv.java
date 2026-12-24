package com.stschool.architecture.util;

import java.io.*;

public  class Csv {
    public  static void readcsvfile() throws IOException {
        File file = new File("D:\\AICW.Data\\products_sample_data.csv");
        BufferedReader bufferReader = new BufferedReader(new FileReader(file));
        String customerdata = bufferReader.readLine();
        while (customerdata != null) {
            System.out.println(customerdata);
             customerdata = bufferReader.readLine();
        }
        bufferReader.close();
    }
}
