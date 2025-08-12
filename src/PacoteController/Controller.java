package PacoteController;

public class Controller {
	public Controller() {
			super();
		}

public int potencia(int n) {
  //Condição de parada, se o valor for 0 ele retorna 0
	if ( n <= 0) {
	return 0;
	
	//senão ele fara a soma do N mais seus anteriores
	} else {
		int soma = n;
		
		return n + potencia (n-1);
			 }
		 }
}