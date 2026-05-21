public class Main {
    public static void main(String[] args) {
        System.out.println("Instanciando 1000arvores em uma floresta\n");
        
        // Executa a estratégia tradicional
        FlorestaSemFlyweight.executar();
        
        // Executa a estratégia otimizada com Flyweight
        FlorestaComFlyweight.executar();
    
    }
}