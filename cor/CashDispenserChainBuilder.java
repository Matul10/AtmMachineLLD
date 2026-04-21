package cor;

public class CashDispenserChainBuilder {
    public static CashDispenser buildChain(){
        CashDispenser d1 = new TwoKCashDispenser();
        CashDispenser d2 = new FiveHunCashDispenser();
        CashDispenser d3 = new OneHunCashDispenser();
        d1.setNextDispenser(d2);
        d2.setNextDispenser(d3);
        return d1;
    }
}
