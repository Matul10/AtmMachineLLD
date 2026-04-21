package state;

import enums.ATMOptionStateEnum;
import model.Card;

public interface ATMState {
    void insertCard(Card card);
    void enterPin(int pin);
    void chooseOption(ATMOptionStateEnum option);
    void dispenseCash(int amount);
    void ejectCard();
}
