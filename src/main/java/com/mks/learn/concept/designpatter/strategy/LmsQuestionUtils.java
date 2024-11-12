package com.mks.learn.concept.designpatter.strategy;

public class LmsQuestionUtils {

    private LmsContents lmsContents;

    public LmsQuestionUtils(LmsContents lmsContents) {
        this.lmsContents = lmsContents;
    }

    public String addQuestion(Object object) {
        return  lmsContents.addLmsQuestion(object);
    }
}
