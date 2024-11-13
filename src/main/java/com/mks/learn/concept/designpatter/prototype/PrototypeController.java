package com.mks.learn.concept.designpatter.prototype;

public class PrototypeController {

    /**
     *Prototype pattern refers to creating duplicate object while keeping performance in mind.
     *This type of design pattern comes under creation pattern as this pattern provides
     *one of the best way to create an object.
     *This pattern involves implementing a prototype interface which tells to create a clone
     *of the current object. This pattern is used when creation of object directly is costly.
     * For example, a object is to be created after a costly database operation.
     * We can cache the object, returns its clone on next request and update the database as
     * and when needed thus reducing database calls.
     */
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
