public class Investimento {
    private String cliente;
    private double valorInicial;
    private int meses;
    private double taxaMensal; // Ex: 1% ao mês

    public Investimento(String cliente, double valorInicial, int meses, double taxaMensal) {
        this.cliente = cliente;
        this.valorInicial = valorInicial;
        this.meses = meses;
        this.taxaMensal = taxaMensal;
    }

    // Fórmula de Juros Compostos: M = P * (1 + i)^n
    public double calcularMontanteFinal() {
        return valorInicial * Math.pow((1 + (taxaMensal / 100)), meses);
    }

    public double calcularLucro() {
        return calcularMontanteFinal() - valorInicial;
    }

    public String getCliente() { return cliente; }
    
    public String formatarRelatorio() {
        return String.format("%s;%.2f;%d;%.2f;%.2f", 
            cliente, valorInicial, meses, taxaMensal, calcularMontanteFinal());
    }
}