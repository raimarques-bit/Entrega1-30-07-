import javax.swing.JOptionPane;

public class JogoAdivinhacao {

    public static void main(String[] args) {
        boolean jogarNovamente = true;

        while (jogarNovamente) {
            int numeroSecreto = (int) (Math.random() * 100) + 1;
            int tentativas = 0;
            boolean acertou = false;

            while (!acertou) {
                String input = JOptionPane.showInputDialog(
                        null, 
                        "Adivinhe um número entre 1 e 100:", 
                        "Jogo de Adivinhação", 
                        JOptionPane.QUESTION_MESSAGE
                );

                // Tratamento caso o usuário cancele ou feche a janela
                if (input == null) {
                    JOptionPane.showMessageDialog(null, "Jogo cancelado!");
                    break;
                }

                try {
                    int palpite = Integer.parseInt(input);
                    tentativas++;

                    if (palpite < 1 || palpite > 100) {
                        JOptionPane.showMessageDialog(null, "Digite um número válido de 1 a 100!", "Aviso", JOptionPane.WARNING_MESSAGE);
                        continue;
                    }

                    if (palpite < numeroSecreto) {
                        JOptionPane.showMessageDialog(null, "Muito baixo! Tente um número maior.", "Dica", JOptionPane.INFORMATION_MESSAGE);
                    } else if (palpite > numeroSecreto) {
                        JOptionPane.showMessageDialog(null, "Muito alto! Tente um número menor.", "Dica", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        acertou = true;
                        String despenho = classificar(tentativas);
                        
                        String mensagemFinal = String.format(
                                "<html><b>Parabéns! Você acertou!</b><br>Número secreto: <b>%d</b><br>Tentativas: <b>%d</b><br>Desempenho: <font color='#2563eb'><b>%s</b></font></html>",
                                numeroSecreto, tentativas, despenho
                        );

                        JOptionPane.showMessageDialog(null, mensagemFinal, "Vitória!", JOptionPane.INFORMATION_MESSAGE);
                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Por favor, digite um número inteiro válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }

            int resposta = JOptionPane.showConfirmDialog(
                    null, 
                    "Deseja jogar novamente?", 
                    "Novo Jogo", 
                    JOptionPane.YES_NO_OPTION, 
                    JOptionPane.QUESTION_MESSAGE
            );

            jogarNovamente = (resposta == JOptionPane.YES_OPTION);
        }

        JOptionPane.showMessageDialog(null, "Obrigado por jogar!");
    }

    static String classificar(int tentativas) {
        if (tentativas >= 1 && tentativas <= 3) {
            return "Incrível!";
        } else if (tentativas >= 4 && tentativas <= 6) {
            return "Muito bom!";
        } else if (tentativas >= 7 && tentativas <= 10) {
            return "Bom!";
        } else {
            return "Continue praticando!";
        }
    }
}