public class Main {
    public static void main(String[] args) {
        PagamentoFactory factory;

        factory = new CartaoFactory();
        Pagamento pagamento1 = factory.criarPagamento();
        pagamento1.processarPagamento(150.00);

        //System.out.println();

        factory = new PixFactory();
        Pagamento pagamento2 = factory.criarPagamento();
        pagamento2.processarPagamento(89.90);


        factory = new BoletoFactory();
        Pagamento pagamento3 = factory.criarPagamento();
        pagamento3.processarPagamento(500.99);
    }
}