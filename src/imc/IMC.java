package imc;

import static java.lang.Math.pow;

public class IMC extends Pessoa {

    public double calculoIMC() {
        return (getPeso()) / pow(getAltura(), 2);
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.printf("IMC: %.2f\n", calculoIMC());
        sobrePeso();
    }

    public void sobrePeso() {
        if(calculoIMC() <= 18.5) {
            System.out.println("Abaixo do peso");
        } else if(calculoIMC() > 18.5 && calculoIMC() <= 24.9) {
            System.out.println("Peso normal");
        } else if(calculoIMC() >= 25 && calculoIMC() <= 29.9) {
            System.out.println("Sobrepeso");
        } else if(calculoIMC() >= 30 && calculoIMC() <= 34.9) {
            System.out.println("Obesidade grau I");
        } else if(calculoIMC() >= 35 && calculoIMC() <= 39.9) {
            System.out.println("Obesidade grau II");
        } else {
            System.out.println("Obesidade grau III (mórbida)");
        }
    }
}
