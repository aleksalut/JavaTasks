public class BankAccount {
    private double minimalnyStanKonta;
    private String owner;
    private double balance;

    public BankAccount(double minimalnyStanKonta,String owner, double balance) throws zadanie6 {
        if (minimalnyStanKonta < 50000) {
            throw new zadanie6("Za mało pieniędzy!");
        }
        this.minimalnyStanKonta = minimalnyStanKonta;
        this.balance = balance;
        this.owner = owner;

    }
        public void deposit ( double amount){
            assert amount > 0 : "Kwota musi być większa od zera ";
            balance += amount;
        }

        public void withdraw(double amount){
        assert balance > 0 : "Saldo poniżej zera!!";
        }


        public void ownerName(String name){
        assert owner !=null : "Puste imię";
        }


    }


