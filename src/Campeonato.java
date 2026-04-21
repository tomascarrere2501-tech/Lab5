import java.util.ArrayList;
public class Campeonato {
    public static void main(String[] args) {
        ArrayList <CocheDeCarreras> lista = new ArrayList<>();
        CocheDeCarreras PLM1 = new PrototipoLM("Maclaren","f1", 340, true);
        CocheDeCarreras PLM2 = new PrototipoLM("AUDI","GT3", 310, false);
        CocheDeCarreras GTuris1 = new GranTurismo("Ford","GT3", 322, 17);
        CocheDeCarreras Gturis2 = new GranTurismo("CHEVI","Raly", 265, 2);
        lista.add(PLM1);
        lista.add(PLM2);
        lista.add(GTuris1);
        lista.add(Gturis2);
        for (CocheDeCarreras x : lista) {
            System.out.println(x.toString());
            x.competir();
        }
    }
}
