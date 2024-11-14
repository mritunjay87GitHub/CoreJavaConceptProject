package com.mks.learn.concept.iofile;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

public class FileLockDemo {
    public static void main(String []args) {

        int key = 2;
        switch (key) {
            case 1:
                fileLock("C:\\MKS_STORAGE_DRIVE\\LEARNING_MATERIAL\\SpringBootNoteBook.txt");
                break;
            case 2:
                fileLockAndRead("C:\\MKS_STORAGE_DRIVE\\LEARNING_MATERIAL\\SpringBootNoteBook.txt");
                break;
        }


    }


    private static void fileLock(String path) {

        FileLock fileLock = null;
        try {
            File file = new File(path);
            System.out.println("File name=="+file.getName());
            /**
             * Use the file channel to create a lock on the file.
             * This method block until it can retrieve the lock.
             */
            FileChannel fileChannel = new RandomAccessFile(file,"rw").getChannel();

            System.out.println("File Locking.....");

            fileLock = fileChannel.lock(); // We can use lock or tryLock

            System.out.println("File Locked.....");

           // fileLock = fileChannel.tryLock();

            fileReader(file);

            Thread.sleep(30000);

            if (fileLock != null) {
                System.out.println("File Releaseing...");
                fileLock.release();
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception exception) {
            exception.printStackTrace();
        }

    }

    private static BufferedReader fileReader(File file) {
        BufferedReader bufferedReader = null;
        try {
            FileReader fileReader = new FileReader(file.getAbsoluteFile());
             bufferedReader = new BufferedReader(fileReader);

            System.out.println("File Reader Start......");

            while (bufferedReader.ready()) {
                System.out.println(bufferedReader.readLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("File Reading Finished...");
        return bufferedReader;
    }

    private static void fileLockAndRead(String path) {

        FileLock fileLock = null;
        try {
            RandomAccessFile file = new RandomAccessFile(path,"rw");

            /**
             * Use the file channel to create a lock on the file.
             * This method block until it can retrieve the lock.
             */
            FileChannel fileChannel = file.getChannel();

            System.out.println("File Locking.....");

            fileLock = fileChannel.tryLock(); // We can use lock or tryLock

            System.out.println("File Locked.....");

            accessThenLockedFile(file);

            if (fileLock != null) {
                System.out.println("File Releaseing...");
                fileLock.release();
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception exception) {
            exception.printStackTrace();
        }

    }

    private static void accessThenLockedFile(RandomAccessFile lockFile) {
        System.out.println("Start File Reading....\n");

        try {
           // FileInputStream input = new FileInputStream(file);
            //int data = input.read();
            System.out.println("File Size is : "+lockFile.length()+" Butes \n");

            int content;
            while ((content = lockFile.read()) != -1){
                System.out.println((char) content);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
