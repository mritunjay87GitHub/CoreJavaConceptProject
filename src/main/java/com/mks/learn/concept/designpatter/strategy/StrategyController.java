package com.mks.learn.concept.designpatter.strategy;

public class StrategyController {
    public static void main(String []args) {
        System.out.println("Strategy Design Pattern...");

        LmsQuestionUtils assignmentServiceImpl = new LmsQuestionUtils(new AssignmentServiceImpl());
        String msg1 = assignmentServiceImpl.addQuestion(new Object());

        LmsQuestionUtils problemResolutionServiceImpl = new LmsQuestionUtils(new ProblemResolutionServiceImpl());
        String msg2 = problemResolutionServiceImpl.addQuestion(new Object());

        LmsQuestionUtils quizServiceImpl = new LmsQuestionUtils(new QuizServiceImpl());
        String msg = quizServiceImpl.addQuestion(new Object());
    }
}
