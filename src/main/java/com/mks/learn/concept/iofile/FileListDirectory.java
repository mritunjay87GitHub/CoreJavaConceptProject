package com.mks.learn.concept.iofile;

import java.io.File;
import java.util.Arrays;

public class FileListDirectory {

    public static void main(String []args) {
        System.out.println("Start...");

        File file = new File("C:\\MKS_STORAGE_DRIVE\\LEARNING_MATERIAL");

        String []fileNames = file.list();

        for (String fileName : fileNames) {
            System.out.println(fileName);
        }

    }

}
