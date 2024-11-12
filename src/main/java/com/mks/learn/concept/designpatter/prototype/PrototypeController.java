package com.mks.learn.concept.designpatter.prototype;

public class PrototypeController {

    public static void main(String []args) throws CloneNotSupportedException{
        System.out.println("Prototype Design Pattern...");

         LmsChatUtils.loadChache();

         LmsChatContentService lmsChatContentService1 = LmsChatUtils.getInstance(1);
         lmsChatContentService1.setChat("Faculty Chating...");

         LmsChatContentService lmsChatContentService2 = LmsChatUtils.getInstance(2);
         lmsChatContentService2.setChat("Mentor Chating...");

         lmsChatContentService1.getChat();
         lmsChatContentService2.getChat();



    }
}
