package com.mks.learn.concept.designpatter.prototype;

public class StudentChatServiceImpl extends LmsChatContentService {

    private String message;

    @Override
    public void getChat() {
        System.out.println(message);
    }

    @Override
    public void setChat(String message) {
        this.message = message;
    }
}
