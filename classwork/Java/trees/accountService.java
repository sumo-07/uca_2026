// package classwork.Java.trees;

import java.util.ArrayList;
import java.util.List;

public class accountService {
    private String name;
    private static List<Integer> amount = new ArrayList<>();

    public static void main(String[] args) throws InterruptedException{
        for (int j = 0; j < 100; j++) {
            int workersCount = 10;

            Thread[] workers = new Thread[workersCount];

            for (int i = 0; i < workersCount; i++) {
                workers[i]= new Depositor();
            }

            for (int i = 0; i < workersCount; i++) {
                workers[i].start();
            }

            // directly calling run will not make a new thread
            // we have to use start()

            for (int i = 0; i < workersCount; i++) {
                workers[i].join();
            }

            if(amount.size() != workersCount) {
                System.out.println("race condition: " + amount + "(" + amount.size() + ")");
            }

            amount= new ArrayList<>();


        }
        

    }

    public static class Depositor extends Thread { // to run parallely we use Thread class
        private final Object mutex= new Object();
        public void run() {
            synchronized (mutex) {
                amount.add(1);

            }   
        }
    }
}
