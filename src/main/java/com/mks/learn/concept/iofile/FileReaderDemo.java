package com.mks.learn.concept.iofile;

import java.io.*;
import java.nio.file.Files;

public class FileReaderDemo {
    public static void main(String []args) {
        //bufferReader();
        readByUsingNio();
    }

    public static void bufferReader() {

        try {
            FileReader fileReader = new FileReader("createAndWriteToFile.txt");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            while (bufferedReader.ready()) {
                String line = bufferedReader.readLine();
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static void readByUsingNio() {

        try {
            File file = new File("createAndWriteToFile.txt");
            byte [] fileBytes = Files.readAllBytes(file.toPath());
            char chr;

            for (byte b: fileBytes ) {
                chr = (char) b;
                System.out.println(chr);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
