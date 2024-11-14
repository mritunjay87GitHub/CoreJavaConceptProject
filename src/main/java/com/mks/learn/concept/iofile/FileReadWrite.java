package com.mks.learn.concept.iofile;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class FileReadWrite {
    public static void main(String []args) {
        System.out.println("FileReadWrite...");

        int key = 2;
        switch (key) {
            case 1:
                createAndWriteToFile("This is the content to write into the file,\n" +
                        "my name is mritunjay.\n" +
                        "Mritunjay is the father of Aadhya and Kuchi.");
                break;
            case 2:
                Map<String, Integer> map = readUniqueWordCount();
                System.out.println(map);
                break;
        }
    }

    private static void createAndWriteToFile(String content) {
        System.out.println("createAndWriteToFile() calling...");
        File file = new File("createAndWriteToFile.txt");


            try {
                while (!file.exists()) {
                    file.createNewFile();
                }
                FileWriter fileWriter = new FileWriter(file.getAbsoluteFile());
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

                bufferedWriter.write(content);
                bufferedWriter.close();

                System.out.println("File Writing Finished...");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }

    private static Map<String, Integer> readUniqueWordCount() {
        System.out.println("readUniqueWordCount() calling...");
        File file = new File("createAndWriteToFile.txt");

        Map<String, Integer> map = null;
            try {
                FileReader fileReader = new FileReader(file.getAbsoluteFile());
                BufferedReader bufferedReader = new BufferedReader(fileReader);

                String product = "";
                boolean flag = false;
                map = new HashMap<>();

                while (bufferedReader.ready()) {
                    String  line = bufferedReader.readLine();

                    StringTokenizer wordsToken = new StringTokenizer(line," ");

                    while (wordsToken.hasMoreElements()) {
                        product = wordsToken.nextToken();
                        flag = map.containsKey(product);
                        if(flag) {
                            map.put(product, (map.get(product)+1));
                        } else {
                            map.put(product, 1);
                        }
                    }

                }
                bufferedReader.close();
                System.out.println("File word counting Finished...");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return map;
    }

}
