
class PagamentoCartao implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de R$ " + valor + " via Cartão...");
        System.out.println("Pagamento com Cartão aprovado.");
    }
}