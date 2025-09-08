import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Er det dag, aften eller nat?");
        String time = input.nextLine();
        System.out.println("Er det høj eller lav trafik?");
        String trafic = input.nextLine();
        System.out.println("Hvilket område er det? bolig, erhverv eller blandet?");
        String area = input.nextLine();
        System.out.println("Er der en nødsituation? true/false");
        boolean emergency = input.nextBoolean();


            if (time.equals("dag") && trafic.equals("lav") || emergency) {
                System.out.println("\uD83D\uDFE9 - Grønt lys");
            } else if (time.equals("aften") || time.equals("nat") && trafic.equals("lav")) {
                System.out.println("\uD83D\uDFE8 - Gult lys");
            } else if (time.equals("nat") && trafic.equals("høj") || area.equals("bolig") && trafic.equals("høj")) {
                System.out.println("\uD83D\uDFE5 - Rødt lys");
            }


            if (area.equals("erhverv") || area.equals("blandet") && trafic.equals("lav")) {
                System.out.println("TILLADT - ADGANG");
            } else if (area.equals("bolig") && time.equals("nat") && emergency == false) {
                System.out.println("FORBUDT - INGEN ADGANG");
            } else {
                System.out.println("FORBUDT - MEN HVIS DET ER NØDSITUATION SÅ KOM DA");
            }




    }
}