import enums.ATMOptionStateEnum;
import enums.ATMStateEnum;
import factory.ATMStateFactory;
import model.Card;
import service.ATMService;

public class Main {
    public static void main(String[] args) {
//        System.out.println("hello");
        Card c1 = new Card(1234,1500,11223344);
        ATMService atmMachine = new ATMService(c1,3,1,1);
        atmMachine.setAtmState(ATMStateFactory.get(ATMStateEnum.IDLE,atmMachine));

        //insert card
        atmMachine.insertCard(c1);


//        CASE: 1  is possible

//        //enter pin
//        atmMachine.enterPin(1234);
//
//        //choose option
//        atmMachine.chooseOption(ATMOptionStateEnum.WITHDRAW);
//
//        //enter amount
//
//        atmMachine.dispenseCash(700);
//        atmMachine.printAvailableNotes();



//        CASE 2:  not possible ( insufficient notes)

//        //enter pin
//        atmMachine.enterPin(1234);
//
//        //choose option
//        atmMachine.chooseOption(ATMOptionStateEnum.WITHDRAW);
//
//        //enter amount
//
//        atmMachine.dispenseCash(900);
//        atmMachine.printAvailableNotes();



//        CASE 3 : amount greater than banks balance
//        //enter pin
//        atmMachine.enterPin(1234);
//
//        //choose option
//        atmMachine.chooseOption(ATMOptionStateEnum.WITHDRAW);
//
//        //enter amount
//
//        atmMachine.dispenseCash(9000);
//        atmMachine.printAvailableNotes();




//        CASE 4 : user doesn't have enough
//        //enter pin
//        atmMachine.enterPin(1234);
//
//        //choose option
//        atmMachine.chooseOption(ATMOptionStateEnum.WITHDRAW);
//
//        //enter amount
//
//        atmMachine.dispenseCash(2000);
//        atmMachine.printAvailableNotes();



        //    wrong pin
        atmMachine.enterPin(12234);

        //choose option
        atmMachine.chooseOption(ATMOptionStateEnum.WITHDRAW);

        //enter amount

        atmMachine.dispenseCash(2000);
        atmMachine.printAvailableNotes();
    }
}
