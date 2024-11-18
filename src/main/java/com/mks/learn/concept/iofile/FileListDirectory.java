package com.mks.learn.concept.iofile;

import java.io.File;
import java.util.Arrays;

public class FileListDirectory {
    /****
     *
     *
     *
     *         In most I/O-based applications, we deal with concurrency, where
     *         several processes do reads/writes to a file. While reading/writing to
     *         a file, we need to ensure that it is not being used by other
     *         processes to ensure data integrity. The Java NIO API provides file
     *         locking at the operating system level (hence it is visible to other
     *         processes) so that other processes cannot access the file. The NIO
     *         API allows the obtaining of shared or exclusive locks on either whole
     *         file or part of the file.
     */
    public static void main(String []args) {
        System.out.println("Start...");

        File file = new File("C:\\MKS_STORAGE_DRIVE\\LEARNING_MATERIAL");

        String []fileNames = file.list();

        for (String fileName : fileNames) {
            System.out.println(fileName);
        }

    }

}
