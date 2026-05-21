import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

// Flyweight
class TipoArvore {
    private String nome;
    private String cor;
    private byte[] textura;

    public TipoArvore(String nome, String cor, byte[] textura) {
        this.nome = nome;
        this.cor = cor;
        this.textura = textura;
    }
}

// Fábrica Flyweight
class FabricaArvore {
    private static final Map<String, TipoArvore> tiposArvore = new HashMap<>();

    public static TipoArvore getTipoArvore(String nome, String cor, byte[] textura) {
        String chave = nome + "-" + cor;
        if (!tiposArvore.containsKey(chave)) {
            tiposArvore.put(chave, new TipoArvore(nome, cor, textura));
        }
        return tiposArvore.get(chave);
    }
}

class ArvoreComFlyweight {
    private int x;
    private int y;
    private TipoArvore tipo; 

    public ArvoreComFlyweight(int x, int y, TipoArvore tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;
    }
}

public class FlorestaComFlyweight {
    public static void executar() {
        byte[] texturaPesada = new byte[100_000]; // ~100 KB compartilhado
        List<ArvoreComFlyweight> floresta = new ArrayList<>();
        Random random = new Random();

        System.gc();
        long memoriaAntes = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

        for (int i = 0; i < 10000; i++) {
            int x = random.nextInt(100);
            int y = random.nextInt(100);
            
            TipoArvore tipo = FabricaArvore.getTipoArvore("Carvalho", "Verde", texturaPesada);
            floresta.add(new ArvoreComFlyweight(x, y, tipo));
        }

        long memoriaDepois = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        double consumoMB = (memoriaDepois - memoriaAntes) / (1024.0 * 1024.0);
        
        System.out.printf("Memoria usada COM Flyweight: %.2f MB%n", consumoMB);
    }
}