package view;
import javax.swing.JOptionPane;
import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		int n, cont = 1;
		n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
		System.out.println("" + n + " possui " + operacao.digitos(n, cont) + " dígito(s) ");
	}
}
