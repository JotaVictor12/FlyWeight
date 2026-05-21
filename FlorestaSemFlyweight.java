import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class ArvoreSemFlyweight {
    private int x;
    private int y;
    private String nome;
    private String cor;
    private byte[] textura;

    public ArvoreSemFlyweight(int x, int y, String nome, String cor, byte[] textura) {
        this.x = x;
        this.y = y;
        this.nome = nome;
        this.cor = cor;
        this.textura = textura;
    }
}

public class FlorestaSemFlyweight {
    public static void executar() {
        byte[] texturaPesada = new byte[100_000]; // ~100 KB por árvore
        List<ArvoreSemFlyweight> floresta = new ArrayList<>();
        Random random = new Random();

        System.gc();
        long memoriaAntes = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

        for (int i = 0; i < 10000; i++) {
            int x = random.nextInt(100);
            int y = random.nextInt(100);
            // .clone() garante que estamos duplicando o array na memória
            floresta.add(new ArvoreSemFlyweight(x, y, "Carvalho", "Verde", texturaPesada.clone()));
        }

        long memoriaDepois = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        double consumoMB = (memoriaDepois - memoriaAntes) / (1024.0 * 1024.0);
        
        System.out.printf("Memoria usada sem Flyweight: %.2f MB%n", consumoMB);
    }
}