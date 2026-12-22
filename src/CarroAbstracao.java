public class CarroAbstracao extends VeiculoAbstracao {

    public CarroAbstracao(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void mover() {
        System.out.println("O carro " + getMarca() + " " + getModelo() + "está se movendo");
    }
}

