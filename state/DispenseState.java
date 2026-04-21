package state;

import cor.CashDispenser;
import cor.CashDispenserChainBuilder;
import enums.ATMOptionStateEnum;
import enums.ATMStateEnum;
import factory.ATMStateFactory;
import model.Card;
import service.ATMService;

public class DispenseState implements ATMState{
    private ATMService atmMachine;
    private CashDispenser cashDispenser = CashDispenserChainBuilder.buildChain();
    public DispenseState(ATMService atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard(Card card) {

    }

    @Override
    public void enterPin(int pin) {

    }

    @Override
    public void chooseOption(ATMOptionStateEnum option) {

    }

    @Override
    public void dispenseCash(int amount) {
        boolean atmHasMoney = atmMachine.getAtmBalance() >= amount;
        if(!atmHasMoney){
            System.out.println("Cannot dispense the amount: " + amount + " Atm doesn't have enough cash!");
            return;
        }
        boolean userHasMoney = atmMachine.cardHasAmount(amount);
        if(!userHasMoney){
            System.out.println("Cannot dispense the amount: " + amount + ", Low balance!");
            return;
        }
        boolean isPossible = cashDispenser.canDispense(amount,atmMachine);
        if(!isPossible){
            System.out.println("Cannot dispense the amount: " + amount + ", insufficient currency notes!!");
        }else{
            cashDispenser.dispense(amount,atmMachine);
            System.out.println("An amount of " + amount + " has been successfully debited from your acc, updated balance is: " + atmMachine.getCardBalance());
        }
        ejectCard();
    }

    @Override
    public void ejectCard() {
        atmMachine.setAtmState(ATMStateFactory.get(ATMStateEnum.IDLE,atmMachine));
        atmMachine.setCurrentCard(null);

        System.out.println("card ejected in dispense state!! ");
    }
}
