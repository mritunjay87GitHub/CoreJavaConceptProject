package com.mks.learn.concept.designpatter.prototype;

public class MentorChatServiceImpl extends LmsChatContentService {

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
