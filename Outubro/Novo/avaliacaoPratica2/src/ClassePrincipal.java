import java.time.LocalDate;

public class ClassePrincipal {

    public static void main(String[] args) {

        Carro c1 = new Carro("Volkwagen", "Gol", "FTX2A45",2010, 21000.00, LocalDate.of(2025,3,14));
        Carro c2 = new Carro("Chevrolet","Onix", "JKM9B12", 2015, 38000.00, LocalDate.of(2025,11,29));
        Carro c3 = new Carro("Honda","Civic", "LPR4C67", 2010, 34000.00, LocalDate.of(2024,6,7));
        Carro c4 = new Carro("Chevrolet","Cruze", "QWE7D89", 2019, 79000.00, LocalDate.of(2026,1,18) );
        Carro c5 = new Carro("Volkswagen", "Polo", "ZTR1F23",2019, 58000.00, LocalDate.of(2025,8,25));

        Revendedora r1 = new Revendedora();

        r1.adicionarVeiculo(c1);
        r1.adicionarVeiculo(c2);
        r1.adicionarVeiculo(c3);
        r1.adicionarVeiculo(c4);
        r1.adicionarVeiculo(c5);

        System.out.println(r1.obterCarroPorPlaca("FTX2A45"));
        System.out.println(r1.buscarCarros("Volkwagen", 21000.00, 10000.00));
        System.out.println(r1.obterCarroMaisCaro(2010));




    }
}
