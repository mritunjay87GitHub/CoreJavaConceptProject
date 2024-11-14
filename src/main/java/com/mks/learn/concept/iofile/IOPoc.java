package com.mks.learn.concept.iofile;

import java.io.*;

public class IOPoc {
    public static void main(String []args) {
        try {
            readWriteData(args);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void readWriteData() throws IOException {
        InputStream inputStream = new BufferedInputStream(System.in);
        PrintStream printStream = System.out;

        char ch = ' ';
        do {
            System.out.println("Enter Char :");
            int b = inputStream.read();
            System.out.println("\n");
            ch = (char)b;
            printStream.write(b);
        } while (ch!='\n');
    }

    private static void readWriteData(String[] args) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

       System.out.println("Enter Id:");
       String id = bufferedReader.readLine();

       System.out.println("Enter Name:");
       String name = bufferedReader.readLine();

       System.out.println("Id="+id+", Name="+name);
    }
}
