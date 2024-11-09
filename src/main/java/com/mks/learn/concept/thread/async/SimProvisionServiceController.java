package com.mks.learn.concept.thread.async;

public class SimProvisionServiceController {

    private SimProvisionService simProvisionService;

    public void registerListener(SimProvisionService simProvisionService) {
        this.simProvisionService = simProvisionService;
    }

    public void proceesTask() {
        /**
         * A new task always execute on new thread
         */
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (simProvisionService != null) {
                    long totalSec = simProvisionService.allocateSimCard();
                    System.out.println("Thread 1 ==="+totalSec);
                }
            }
        }).start();

        /**
         * A new task always execute on new thread
         */
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (simProvisionService != null) {
                    long totalSec = simProvisionService.bssUpdate();
                    System.out.println("Thread 2 ==="+totalSec);
                }
            }
        }).start();
    }
    public static void main(String []args) {
        SimProvisionServiceController controller = new SimProvisionServiceController();
        SimProvisionService provisionService = new SimProvisionServiceImpl();
        controller.registerListener(provisionService);
        controller.proceesTask();
    }
}
