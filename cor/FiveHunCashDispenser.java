package cor;

import service.ATMService;

public class FiveHunCashDispenser implements CashDispenser{
    private CashDispenser next;
    @Override
    public void setNextDispenser(CashDispenser next) {
        this.next = next;
    }

    @Override
    public boolean canDispense(int amount, ATMService atmMachine) {
        int notesAvailable = atmMachine.getFiveHunNoteCount();
        int notes = Math.min(notesAvailable,amount/500);
        int remainder = amount - notes*500;
        return remainder == 0 || (next != null && next.canDispense(remainder,atmMachine));
    }

    @Override
    public void dispense(int amount, ATMService atmMachine) {
        int notesAvailable = atmMachine.getFiveHunNoteCount();
        int notes = Math.min(notesAvailable,amount/500);
        int remainder = amount - notes*500;

        atmMachine.setFiveHunNoteCount(notesAvailable-notes);
        int currentBalance = atmMachine.getAtmBalance();
        atmMachine.setAtmBalance(currentBalance - notes*500);

        if(remainder == 0) return;
        next.dispense(remainder,atmMachine);
    }
}
