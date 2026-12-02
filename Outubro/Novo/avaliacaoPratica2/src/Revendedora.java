import java.util.ArrayList;
import java.util.List;


    public class Revendedora {

        private List<Carro> carros;

        public Revendedora() {
           this.carros = new ArrayList<Carro>();
        }

        public void adicionarVeiculo(Carro c) {

            carros.add(c);
        }
        // Um carro a partir de sua placa, retornando null caso o carro nao exista;

        public Carro obterCarroPorPlaca (String placa){
            for (Carro c : carros){
                if (c.getPlaca().equals(placa)){
                    return c;
                }
            }
            return null;
        }


        // Todos os carros de uma determinada marca, cujo preco esteja entre um intervalo de X e Y;

        public List<Carro> buscarCarros (String marca, double precoInicial, double precoFinal){

            List<Carro> buscarCarros = new ArrayList<>();

            for (Carro c : carros){
                if (marca.equals(c.getMarca()) && c.getPreco() >= precoInicial && c.getPreco() <= precoFinal){
                    buscarCarros.add(c);

                }
            }
            return buscarCarros;
        }



        // O carro mais caro de um determinado ano;

        public Carro obterCarroMaisCaro (int ano){
            Carro obterCarroMaisCaro = null;
            double precoMaior = Double.MIN_VALUE;

            for (Carro c : carros) {
                if (c.getPreco() > precoMaior){
                    obterCarroMaisCaro = c;
                    precoMaior = c.getPreco();
                }
            }
            return obterCarroMaisCaro;
        }


    }

