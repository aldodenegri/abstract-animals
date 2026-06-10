import org.lessons.java.abstract_animals.Animale;
import org.lessons.java.abstract_animals.Cane;
import org.lessons.java.abstract_animals.Aquila;
import org.lessons.java.abstract_animals.Passerotto;
import org.lessons.java.abstract_animals.Delfino;
import org.lessons.java.abstract_animals.IVolante;
import org.lessons.java.abstract_animals.INuotante;

public class App {
    public static void main(String[] args) throws Exception {
        Animale cane = new Cane();
        Animale aquila = new Aquila();  
        Animale passerotto = new Passerotto();
        Animale delfino = new Delfino();

        Animale[] animali = {cane, aquila, passerotto, delfino};
        for (Animale animale : animali) {
            System.out.println(animale.getClass().getSimpleName() + ":");
            animale.verso();
            animale.mangia();
            animale.dormi();
            if (animale instanceof IVolante) {
                faiVolare((IVolante) animale);
            }
            else if (animale instanceof INuotante) {
                faiNuotare((INuotante) animale);
            }
            else {
                System.out.println("Sto nella terra ferma :(");
            }
            System.out.println("================================");
        }
    }
    public static void faiVolare(IVolante animale) {
        animale.vola();
    }
    public static void faiNuotare(INuotante animale) {
        animale.nuota();
    }
}
