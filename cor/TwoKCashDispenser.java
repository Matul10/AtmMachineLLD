package cor;

import service.ATMService;

public class TwoKCashDispenser implements CashDispenser{
    private CashDispenser next;
    @Override
    public void setNextDispenser(CashDispenser next) {
        this.next = next;
    }

    @Override
    public boolean canDispense(int amount, ATMService atmMachine) {
        int notesAvailable = atmMachine.getTwoKNoteCount();
        int notes = Math.min(notesAvailable,amount/2000);
        int remainder = amount - notes*2000;
        return remainder == 0 || (next != null && next.canDispense(remainder,atmMachine));
    }

    @Override
    public void dispense(int amount, ATMService atmMachine) {
        int notesAvailable = atmMachine.getTwoKNoteCount();
        int notes = Math.min(notesAvailable,amount/2000);
        int remainder = amount - notes*2000;

        atmMachine.setTwoKNoteCount(notesAvailable-notes);
        int currentBalance = atmMachine.getAtmBalance();
        atmMachine.setAtmBalance(currentBalance - notes*2000);

        if(remainder == 0) return;
        next.dispense(remainder,atmMachine);
    }
}
