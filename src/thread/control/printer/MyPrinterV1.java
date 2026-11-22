package thread.control.printer;

import util.ThreadUtils;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ConcurrentLinkedQueue;

import static util.MyLogger.log;

public class MyPrinterV1 {

    public static void main(String[] args) {

        Printer printer = new Printer();
        Thread printerThread = new Thread(printer, "printer");
        printerThread.start();

        Scanner userInput = new Scanner(System.in);
        while (true) {
            log("프린터할 문서를 입력하세요. 종료 (q) : ");
            String input = userInput.nextLine();
            if(input.equals("q")){
                printer.work = false;
                break;
            }
            printer.addJob(input);
        }
    }

    static class Printer implements Runnable {
        volatile boolean work = true;
        Queue<String> jobQueue = new ConcurrentLinkedQueue<>();

        @Override
        public void run() {
            while (work) {
                if(jobQueue.isEmpty()){
                    continue; //jobQueue가 Empty이면 다시 while로
                }

                String job = jobQueue.poll();
                log("출력 시작 : "+job+", 대기 문서:  "+jobQueue);
                ThreadUtils.sleep(3000);
                log("출력 완료");
            }

            log("Printer 종료");
        }

        public void addJob(String job){
            jobQueue.offer(job);
        }
    }
}
