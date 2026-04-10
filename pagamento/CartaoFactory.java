
class CartaoFactory extends PagamentoFactory {
    @Override
    public Pagamento criarPagamento() {
        return new PagamentoCartao();
    }
}