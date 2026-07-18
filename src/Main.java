import imc.IMC;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Locale.setDefault(Locale.US);

    var imc = new IMC();

    imc.setNome("Vianê");
    imc.setIdade(28);
    imc.setAltura(1.75);
    imc.setPeso(90);

    imc.exibirInformacoes();
}
