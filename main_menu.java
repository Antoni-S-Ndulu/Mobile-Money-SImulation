import java.util.Scanner;
public class main_menu{
    int choice;

    main_menu(int choice){
        this.choice  = choice;
    }

    void tuma_pesa(int choice_tuma_pesa){
        switch (choice_tuma_pesa) {
            case 1:
                System.out.println("Ingiza namba ya simu");
                break;

            case 2:
                System.out.println("Tuma Pesa Kimataifa");
                break;

            case 3:
                System.out.println("Kwenda Benki");
                break;

            case 4:
                System.out.println("Kwenda Mitandao Mingine");
                break;

            case 5:
                System.out.println("Tuma na ya kutolea");
                break;

            default:
                System.out.println("Chaguo lako si sahihi");
                break;
        }
    }
    void display_main_menu(){
        switch (this.choice) {
            case 1:
                System.out.println("Tuma Pesa");
                break;

            case 2:
                System.out.println("Toa Pesa");
                break;

            case 3:
                System.out.println("Nunua kifurushi");
                break;

            case 4:
                System.out.println("Lipa kwa M-Pesa");
                break;

            case 5:
                System.out.println("Mikopo na Akiba");
                break;

            case 6:
                System.out.println("Huduma za kifedha");
                break;

            case 7:
                System.out.println("Tuzo");
                break;

            case 8:
                System.out.println("Jihudumie");
                break;

            case 9:
                System.out.println("Mwendokasi");
                break;

            default:
                System.out.println("Chaguo si sahihi");
                break;
        }
    }

    void loop_main_menu(){
        boolean control = true;
        while (control){

            //instance of scanner

            //enter T to exit or press any character to continue
            System.out.println("Bofya 't' kutoka, au bofya chochote kuendelea kutumia M-Pesa");
            Scanner loop = new Scanner(System.in);
            char exit = loop.next().charAt(0);

            if (exit == 'T' | exit == 't') {
                control = false;
            }
            else{
                display_main_menu();
            }
        }
    }
}