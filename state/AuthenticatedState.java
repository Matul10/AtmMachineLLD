package state;

import enums.ATMOptionStateEnum;
import enums.ATMStateEnum;
import factory.ATMOptionStateFactory;
import factory.ATMStateFactory;
import model.Card;
import service.ATMService;

public class AuthenticatedState implements ATMState{
    private ATMService atmMachine;

    public AuthenticatedState(ATMService atmMachine) {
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
        atmMachine.setAtmState(ATMOptionStateFactory.get(option,atmMachine));
    }

    @Override
    public void dispenseCash(int amount) {

    }

    @Override
    public void ejectCard() {
        atmMachine.setAtmState(ATMStateFactory.get(ATMStateEnum.IDLE,atmMachine));
        atmMachine.setCurrentCard(null);
        System.out.println("card ejected in authenticated state!! ");

    }
}
