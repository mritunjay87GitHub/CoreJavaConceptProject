package com.mks.learn.concept.designpatter.prototype;

public abstract class LmsChatContentService implements Cloneable{

    public  int objectId;

    public int getObjectId() {
        return objectId;
    }

    public void setObjectId(int objectId) {
        this.objectId = objectId;
    }

    abstract public void getChat();
    abstract public void setChat(String message);

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
