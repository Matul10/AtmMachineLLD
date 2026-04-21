package cor;

import service.ATMService;

public class OneHunCashDispenser implements CashDispenser{
    private CashDispenser next;
    @Override
    public void setNextDispenser(CashDispenser next) {
        this.next = next;
    }

    @Override
    public boolean canDispense(int amount, ATMService atmMachine) {
        int notesAvailable = atmMachine.getOneHunNoteCount();
        int notes = Math.min(notesAvailable,amount/100);
        int remainder = amount - notes*100;
        return remainder == 0 || (next != null && next.canDispense(remainder,atmMachine));
    }

    @Override
    public void dispense(int amount, ATMService atmMachine) {
        int notesAvailable = atmMachine.getOneHunNoteCount();
        int notes = Math.min(notesAvailable,amount/100);
        int remainder = amount - notes*100;

        atmMachine.setOneHunNoteCount(notesAvailable-notes);
        int currentBalance = atmMachine.getAtmBalance();
        atmMachine.setAtmBalance(currentBalance - notes*100);

        if(remainder == 0) return;
        next.dispense(remainder,atmMachine);
    }
}
