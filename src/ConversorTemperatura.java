import javax.swing.JOptionPane;

public class ConversorTemperatura {

    public static void main(String[] args) {
        String[] conversoes = {
            "°C -> °F", 
            "°C -> K", 
            "°F -> °C", 
            "°F -> K", 
            "K -> °C", 
            "K -> °F", 
            "Sair"
        };

        while (true) {
            int op = JOptionPane.showOptionDialog(
                    null,
                    "Escolha a conversão de temperatura desejada:",
                    "Conversor de Temperatura",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    conversoes,
                    conversoes[0]
            );

            if (op == 6 || op == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Saindo do conversor. Até logo!");
                break;
            }

            try {
                String input = JOptionPane.showInputDialog(null, "Digite a temperatura a ser convertida:");
                if (input == null) continue;

                double valor = Double.parseDouble(input.replace(",", "."));

                // Validação de limites físicos de Kelvin (< 0 K é impossível)
                if ((op == 1 && valor < -273.15) || 
                    (op == 3 && valor < -459.67) || 
                    ((op == 4 || op == 5) && valor < 0)) {
                    
                    JOptionPane.showMessageDialog(
                            null, 
                            "Temperatura abaixo do zero absoluto (0 Kelvin)! Operação fisicamente impossível.", 
                            "Aviso", 
                            JOptionPane.WARNING_MESSAGE
                    );
                    continue;
                }

                double resultado = converter(valor, op);

                String html = String.format(
                        "<html>Resultado da conversão: <font color='#2563eb'><b>%.2f</b></font></html>", 
                        resultado
                );

                JOptionPane.showMessageDialog(null, html, "Temperatura Convertida", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, insira um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    static double converter(double valor, int tipo) {
        switch (tipo) {
            case 0: return (valor * 9.0 / 5.0) + 32.0;            // °C -> °F
            case 1: return valor + 273.15;                         // °C -> K
            case 2: return (valor - 32.0) * 5.0 / 9.0;            // °F -> °C
            case 3: return (valor - 32.0) * 5.0 / 9.0 + 273.15;   // °F -> K
            case 4: return valor - 273.15;                         // K -> °C
            case 5: return (valor - 273.15) * 9.0 / 5.0 + 32.0;   // K -> °F
            default: return 0;
        }
    }
}