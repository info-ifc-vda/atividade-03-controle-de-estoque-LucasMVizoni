public class Produto {
    
    private String nome;
    private double preco;
    private int codigo;
    private int quantidadeEstoque;
    private int estoqueMinimo;

    public Produto(String nome, double preco, int codigo, int quantidadeEstoque, int estoqueMinimo){

        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
        
    }

    public void venderQuantidade(int quantidade, int porcento){

        if(quantidade > quantidadeEstoque){

            System.out.println("Não é possivel vender mais do que há em estoque");

        }else{

            System.out.println("Produto vendido com sucesso pelo preço total de R$ "+(quantidade * aplicarDesconto(porcento)));
            System.out.println("Estoque antes da venda: "+quantidadeEstoque);
            quantidadeEstoque -= quantidade;
            System.out.println("Estoque pós venda: "+quantidadeEstoque);
            if(verificaEstoqueBaixo()){
                System.out.println("O estoque está Baixo, Repor quando possivel!");
            }

        }
    }

    public void reporQuantidade(int quantidade){

        if(quantidade < 0){

            System.out.println("Não é possivel repor uma quantidade negativa!");

        }else{

            System.out.println("A quantidade foi adicionada ao Estoque!");
            quantidadeEstoque += quantidade;
            System.out.println("Estoque atualizado: "+quantidadeEstoque);

        }
    }

    public double aplicarDesconto(double porcento){
        double novoPreco = preco - (preco * (porcento/100));
        return novoPreco;
    }

    private boolean verificaEstoqueBaixo(){

        if(quantidadeEstoque < estoqueMinimo){
            return true;
        }else{
            return false;
        }

    }

}


