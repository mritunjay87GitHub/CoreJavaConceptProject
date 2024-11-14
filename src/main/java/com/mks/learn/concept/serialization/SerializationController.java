package com.mks.learn.concept.serialization;

import java.io.*;

public class SerializationController {

    public static void main(String []args) throws IOException {
        System.out.println("Start...");
        FileOutputStream fileOutputStream = null;
        ObjectOutputStream objectOutputStream = null;
        FileInputStream fileInputStream = null;
        ObjectInputStream objectInputStream = null;

        String fileName = "SerializationFile.ser";

         try {
             SerializeModel serializeModel = new SerializeModel("Mritunjay",37,9632102266l,1234543);

             fileOutputStream = new FileOutputStream(fileName);

             objectOutputStream = new ObjectOutputStream(fileOutputStream);
             objectOutputStream.writeObject(serializeModel);
             consolePrint("Serialized Object Data : ",serializeModel);
             serializeModel.age = 50;

             fileInputStream = new FileInputStream(fileName);
             objectInputStream = new ObjectInputStream(fileInputStream);

             SerializeModel serializeModel2 = (SerializeModel) objectInputStream.readObject();

             consolePrint("De-Serialized Object Data : ",serializeModel);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
             throw new RuntimeException(e);
        } catch (Exception e) {
             throw new RuntimeException(e);
        } finally {
             fileOutputStream.close();
             objectOutputStream.close();
             fileInputStream.close();
             objectInputStream.close();
         }
    }

    public static void consolePrint(String msg, SerializeModel model) {

        System.out.println("");
        System.out.println(msg);
        System.out.println("Name=="+model.getName());
        System.out.println("Age=="+model.getAge());
        System.out.println("Phone=="+model.getPhoneNumber());
        System.out.println("Defulat Salary=="+model.getDefaultSalary());

    }

}
