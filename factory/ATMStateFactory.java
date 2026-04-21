package factory;

import enums.ATMStateEnum;
import service.ATMService;
import state.*;

public class ATMStateFactory {
    public static ATMState get(ATMStateEnum state, ATMService atmMachine){
        return  switch (state){
            case IDLE -> new IdleState(atmMachine);
            case CARDINSERTED -> new CardInsertedState(atmMachine);
            case AUTHENTICATED -> new AuthenticatedState(atmMachine);
//            case DISPENSE -> new DispenseState(atmMachine);
            default -> throw new IllegalArgumentException("invalid atm state");
        };
    }
}
