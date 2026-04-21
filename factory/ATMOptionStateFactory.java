package factory;

import enums.ATMOptionStateEnum;
import service.ATMService;
import state.ATMState;
import state.DispenseState;

public class ATMOptionStateFactory {
    public static ATMState get(ATMOptionStateEnum option, ATMService atmMachine){
        return switch (option){
            case WITHDRAW -> new DispenseState(atmMachine);
            default -> throw new IllegalArgumentException("invalid option");
        };
    }
}
