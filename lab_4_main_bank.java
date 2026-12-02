import transaction.*;
import reports.*;
class bank
{
    public static void main(String ar[])
    {
        System.out.println("Virupaksh | 1BM26CS487-T \n");

        lab_4_package_transaction_account acc = new lab_4_package_transaction_account (42148547,10000);
        acc.deposit(1000);
        acc.withdraw(1500);
        acc.withdraw(1200);

        lab_4_package_reports_transactionreport t = new lab_4_package_reports_transactionreport();
        t.generatereport(acc); 
    }
}