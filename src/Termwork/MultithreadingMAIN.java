package Termwork;
/*14) Write a program MultiThreads that creates two threads-one thread with the
name CSthread and the other thread named ITthread. Each thread should
display its respective name and execute after a gap of 500 milliseconds. Each thread should also display a number indicating the number of times it got a chance to execute.
*/
class THREAD extends Thread {
    private String s;
    private int count;

    THREAD(String s) {
        this.s = s;
        this.count = 0;
    }

    public void run() {
        try {
            while (count < 5) { // Run 5 times
                sleep(500);
                System.out.println(s + " thread: " + (++count));
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted Exception caught: " + e);
        }
    }
}

public class MultithreadingMAIN {

    public static void main(String[] args) {
        THREAD CS = new THREAD("CS");
        CS.start();

        THREAD IT = new THREAD("IT");
        IT.start();
    }
}
