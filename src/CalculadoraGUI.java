import javax.swing.JOptionPane;

public class CalculadoraGUI {

    public static void main(String[] args) {
        String[] operacoes = {"Somar", "Subtrair", "Multiplicar", "Dividir", "Sair"};

        while (true) {
            int op = JOptionPane.showOptionDialog(
                    null,
                    "Escolha a operação:",
                    "Calculadora",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    operacoes,
                    operacoes[0]
            );

            // Se o usuário clicar em Sair (índice 4) ou fechar a janela (X)
            if (op == 4 || op == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Até a próxima!");
                break;
            }

            try {
                double a = Double.parseDouble(JOptionPane.showInputDialog(null, "Primeiro número:"));
                double b = Double.parseDouble(JOptionPane.showInputDialog(null, "Segundo número:"));

                double resultado = calcular(a, b, op);

                String simbolo;
                switch (op) {
                    case 0: simbolo = "+"; break;
                    case 1: simbolo = "-"; break;
                    case 2: simbolo = "*"; break;
                    default: simbolo = "/"; break;
                }

                String html = String.format(
                        "<html>Resultado de <b>%.2f %s %.2f</b> = <font color='#2563eb'><b>%.2f</b></font></html>",
                        a, simbolo, b, resultado
                );

                JOptionPane.showMessageDialog(null, html, "Resultado", JOptionPane.INFORMATION_MESSAGE);

            } catch (ArithmeticException e) {
                JOptionPane.showMessageDialog(null, "Não é possível dividir por zero!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Digite apenas números válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (NullPointerException e) {
                // Caso o usuário cancele o showInputDialog
                JOptionPane.showMessageDialog(null, "Operação cancelada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    static double calcular(double a, double b, int op) {
        switch (op) {
            case 0: return a + b;
            case 1: return a - b;
            case 2: return a * b;
            case 3:
                if (b == 0) throw new ArithmeticException("Divisão por zero");
                return a / b;
            default: throw new IllegalArgumentException("Operação inválida");
        }
    }
}