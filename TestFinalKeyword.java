class ExemploFinal {
	
	// Definicao de Constante - uso de final.
	final int CODIGO_FIXO = 10;

	// Metodo final
	final void meuMetodo() {
	System.out.println("Este e um metodo final.");

	}
}


public class TestFinalKeyword {
	public static void main(String[] args) {
		ExemploFinal testFinal = new ExemploFinal();

		testFinal.CODIGO_FIXO = 45345; // testando codigo fixo = erro (comente para o codigo rodar)
		int testFinalVariableLocal = 777;
		testFinalVariableLocal = 333; //subscreveu
		testFinalVariableLocal = 157; //subscreveu
		System.out.println("Valor da variavel local: " + testFinalVariableLocal);

		//testFinal.CODIGO_FIXO = 555; // -> Erro de compilacao!
		System.out.println("Valor da constante: " + testFinal.CODIGO_FIXO);
		testFinal.meuMetodo();

	}
}