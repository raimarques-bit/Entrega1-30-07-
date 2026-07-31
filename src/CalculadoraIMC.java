import javax.swing.JOptionPane;

public class CalculadoraIMC {

    public static void main(String[] args) {
        try {
            String nome = JOptionPane.showInputDialog(null, "Digite seu nome:");
            if (nome == null || nome.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nome inválido ou operação cancelada.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String strPeso = JOptionPane.showInputDialog(null, "Digite seu peso (kg):");
            if (strPeso == null) return;
            double peso = Double.parseDouble(strPeso.replace(",", "."));

            String strAltura = JOptionPane.showInputDialog(null, "Digite sua altura (m):");
            if (strAltura == null) return;
            double altura = Double.parseDouble(strAltura.replace(",", "."));

            if (peso <= 0 || altura <= 0) {
                JOptionPane.showMessageDialog(null, "Peso e altura devem ser valores positivos!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double imc = peso / (altura * altura);
            String[] categoriaInfo = getCategoria(imc);
            String categoria = categoriaInfo[0];
            String cor = categoriaInfo[1];

            String html = String.format(
                    "<html><b>%s</b><br>IMC: <font color='%s'><b>%.1f</b></font><br>Categoria: <b>%s</b></html>",
                    nome, cor, imc, categoria
            );

            JOptionPane.showMessageDialog(null, html, "Resultado IMC", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, insira valores numéricos válidos para peso e altura!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    static String[] getCategoria(double imc) {
        if (imc < 18.5) {
            return new String[]{"Abaixo do peso", "#3b82f6"}; // Azul
        } else if (imc <= 24.9) {
            return new String[]{"Peso normal", "#16a34a"};   // Verde
        } else if (imc <= 29.9) {
            return new String[]{"Sobrepeso", "#f97316"};     // Laranja
        } else {
            return new String[]{"Obesidade", "#dc2626"};     // Vermelho
        }
    }
}