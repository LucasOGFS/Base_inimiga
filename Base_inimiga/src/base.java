import java.util.Scanner;

public class base {

    private int ds = 0, ys = 0, dm = 0, ym = 0;
    private int tempo = 0;
    public static void main(String[] args){
        base b = new base();
        b.calcularTempo();
    }

    private void calcularTempo(){
        try(Scanner input = new Scanner(System.in)){
            String[] gs = input.nextLine().split(" ");
            String[] gm = input.nextLine().split(" ");

            ds = Integer.parseInt(gs[0]);
            ys = Integer.parseInt(gs[1]);
            dm = Integer.parseInt(gm[0]);
            ym = Integer.parseInt(gm[1]);

            for (int t = 1; t <= 5000; t++) {

                boolean primeiro = (t + ds) % ys == 0;
                boolean segundo = (t + dm) % ym == 0;

                if (primeiro && segundo) {
                    System.out.println(t);
                    break;
                }

            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
