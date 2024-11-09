package com.mks.learn.concept.thread.rnd;

public class ManagerThread implements Runnable{
    private final String name;

    public ManagerThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
       message(1);
       message(2l);
    }

    public static void main(String args[]) {
        Thread thread1 = new Thread(new ManagerThread("Aadhya"));
        Runnable thread2 = new Thread(new ManagerThread("Atishay"));

        thread1.start();
        thread2.run();
    }

    private synchronized void message(int id) {
        System.out.println(name+"_"+id+"\t");
    }
    private void message(long id) {
        System.out.println(name+"-"+id+"\t");
    }


}
