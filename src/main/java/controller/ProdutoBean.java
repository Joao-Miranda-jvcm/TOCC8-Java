package controller;

import DAO.ProdutoDAO;
import model.ItemCarrinho;
import model.Produto;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class ProdutoBean implements Serializable {

    private ProdutoDAO dao = new ProdutoDAO();
    private List<Produto> produtos;
    private List<ItemCarrinho> carrinho = new ArrayList<>();

    private Produto produto = new Produto();

    public List<Produto> getProdutos() {
        if (produtos == null) {
            produtos = dao.listarTodos();
        }
        return produtos;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public List<ItemCarrinho> getCarrinho() {
        return carrinho;
    }

    public double getTotalCarrinho() {
        return carrinho.stream()
                       .mapToDouble(item -> item.getProduto().getPreco() * item.getQuantidade())
                       .sum();
    }


    public void salvar() {
        if (produto.getCodigo() == null || produto.getCodigo() == 0) {
            dao.salvar(produto); 
        } else {
            dao.editar(produto); 
        }
        produto = new Produto(); 
        produtos = dao.listarTodos();
    }
    
    public void remover(Produto p) {
    	dao.remover(p.getCodigo());
    	produtos.remove(p);
    }
    
    public void editar(Produto p) {
        this.produto = p;
    }

    public void adicionarAoCarrinho(Produto p) {
    	if (p.getQtde() > 0) {
            
            p.setQtde(p.getQtde() - 1);
            
            for (ItemCarrinho item : carrinho) {
                if (item.getProduto().getCodigo().equals(p.getCodigo())) {
                    item.setQuantidade(item.getQuantidade() + 1);
                    return;
                }
            }

            carrinho.add(new ItemCarrinho(p, 1));
        }
    }

    public void removerDoCarrinho(ItemCarrinho item) {
    	carrinho.remove(item);

        for (Produto prod : getProdutos()) {
            if (prod.getCodigo().equals(item.getProduto().getCodigo())) {
                prod.setQtde(prod.getQtde() + item.getQuantidade());
                dao.editar(prod);
                break;
            }
        }
    }
}
