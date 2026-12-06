package thread.sync;

import util.ThreadUtils;

import static util.MyLogger.log;

public class BankAccountV3 implements BankAccount{

    private int balance;

    public BankAccountV3(int initialbalance) {
        this.balance = initialbalance;
    }

    @Override
    public synchronized boolean withdraw(int amount) {
        log("거래 시작 : "+ getClass().getSimpleName());
        //잔고가 출금액 보다 적으면, 진행하면 안됨

        synchronized (this) {
            log("검증 시작 출금액 : "+amount + ", 잔액 : "+balance);
            if(balance < amount){
                log("검증 실패: "+amount + ", 잔액 : "+balance);
                return false;
            }

            //잔고가 출금액 보다 많으면, 진행
            log("검증 완료: "+amount + ", 잔액 : "+balance);
            ThreadUtils.sleep(1000);
            balance = balance - amount;

            log("출금 완료: "+amount + ", 잔액 : "+balance);
        }

        log("거래 종료");
        return true;
    }

    @Override
    public synchronized int getBalance() {
        return 0;
    }
}
