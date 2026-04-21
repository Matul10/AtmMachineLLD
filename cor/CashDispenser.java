package cor;

import service.ATMService;

public interface CashDispenser {
    void setNextDispenser(CashDispenser next);
    boolean canDispense(int amount, ATMService atmMachine);
    void dispense(int amount, ATMService atmMachine);
}
