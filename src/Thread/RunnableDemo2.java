package Thread;

//class Demo5 implements Runnable{
//    public  void run(){
//        for(int i=1; i<=25; i++){
//            System.out.println("Hello");
//            // two ways to handle the exception
//            // Thread.sleep(1000);
//            try{Thread.sleep(1000);} catch(Exception e){}
//        }
//    }
//}
//class Demo6 implements Runnable{
//    public  void run(){
//        for(int i=1; i<=25; i++){
//            System.out.println("Hiiii");
//            // two ways to handle the exception
//            // Thread.sleep(1000);
//            try{Thread.sleep(1000);} catch(Exception e){}
//        }
//    }
//}

public class RunnableDemo2 {
    public static void main(String[] args) {
//        Demo5 d1 = new Demo5();
//        Demo6 d2 = new Demo6();

        Runnable d1 = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 25; i++) {
                    System.out.println("Hello");
                    // two ways to handle the exception
                    // Thread.sleep(1000);
                    try {Thread.sleep(1000);} catch (Exception e){}
                }
            }
        };

        Runnable d2 = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 25; i++) {
                    System.out.println("Hiii");
                    // two ways to handle the exception
                    // Thread.sleep(1000);
                    try {Thread.sleep(1000);} catch (Exception e){}
                }
            }
        };

//        OR

        Thread t1 = new Thread(  new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 25; i++) {
                    System.out.println("Hello");
                    // two ways to handle the exception
                    // Thread.sleep(1000);
                    try {Thread.sleep(1000);} catch (Exception e){}
                }
            }
        });

        Thread t2 = new Thread(  new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 25; i++) {
                    System.out.println("Hiii");
                    // two ways to handle the exception
                    // Thread.sleep(1000);
                    try {Thread.sleep(1000);} catch (Exception e){}
                }
            }
        });

        t1.start();
        try {Thread.sleep(100);} catch (Exception e){}
        t2.start();

    }
}