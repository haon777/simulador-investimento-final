import java.io.PrintWriter;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        ArrayList<Investimento> historico = new ArrayList<>();
        
        while (true) {
            String menu = "--- ITAÚ INVESTIMENTOS - PROJETO FINAL ---\n" +
                          "1. Nova Simulação\n" +
                          "2. Ver Histórico Atual\n" +
                          "3. Exportar Relatório e Sair";
            
            String op = JOptionPane.showInputDialog(menu);
            if (op == null || op.equals("3")) break;

            if (op.equals("1")) {
                try {
                    String nome = JOptionPane.showInputDialog("Nome do Cliente:");
                    double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor Inicial (R$):"));
                    int tempo = Integer.parseInt(JOptionPane.showInputDialog("Tempo (Meses):"));
                    double taxa = Double.parseDouble(JOptionPane.showInputDialog("Taxa Mensal (%):"));

                    Investimento inv = new Investimento(nome, valor, tempo, taxa);
                    historico.add(inv);

                    String result = String.format("Resultado para %s:\nMontante Final: R$ %.2f\nLucro: R$ %.2f", 
                                    inv.getCliente(), inv.calcularMontanteFinal(), inv.calcularLucro());
                    JOptionPane.showMessageDialog(null, result);

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Erro nos dados. Tente novamente.");
                }

            } else if (op.equals("2")) {
                String lista = "HISTÓRICO DE SIMULAÇÕES:\n";
                for (Investimento i : historico) {
                    lista += i.getCliente() + " - Final: R$ " + String.format("%.2f", i.calcularMontanteFinal()) + "\n";
                }
                JOptionPane.showMessageDialog(null, lista);
            }
        }

        // EXPORTAÇÃO FINAL
        try (PrintWriter writer = new PrintWriter("relatorio_investimentos.csv")) {
            writer.println("Cliente;Valor_Inicial;Meses;Taxa;Montante_Final");
            for (Investimento i : historico) {
                writer.println(i.formatarRelatorio());
            }
            JOptionPane.showMessageDialog(null, "Relatório final gerado com sucesso! Meta 20/20 atingida!");
        } catch (Exception e) {
            System.out.println("Erro ao salvar.");
        }
    }
}