package com.mks.learn.concept.designpatter.strategy;

/**
 *Strategy pattern, a class behavior or its algorithm can be changed at run time.
 *This type of design pattern comes under behavior pattern. In Strategy pattern,
 *we create objects which represent various strategies and a context object
 *whose behavior varies as per its strategy object.
 *The strategy object changes the executing algorithm of the context object.
 */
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
