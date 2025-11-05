package com.sorveteria.cloudice.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "sorvetes")
public class Sorvete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String sabor;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(length = 500)
    private String descricao;

    @Column(name = "em_estoque")
    private Boolean emEstoque;

    @Column(name = "imagem_url", length = 1000)
    private String imagemUrl;

    // Construtores
    public Sorvete() {
    }

    public Sorvete(String sabor, BigDecimal preco, String descricao, Boolean emEstoque) {
        this.sabor = sabor;
        this.preco = preco;
        this.descricao = descricao;
        this.emEstoque = emEstoque;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getEmEstoque() {
        return emEstoque;
    }

    public void setEmEstoque(Boolean emEstoque) {
        this.emEstoque = emEstoque;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    @Override
    public String toString() {
        return "Sorvete{" +
                "id=" + id +
                ", sabor='" + sabor + '\'' +
                ", preco=" + preco +
                ", descricao='" + descricao + '\'' +
                ", emEstoque=" + emEstoque +
                ", imagemUrl='" + imagemUrl + '\'' +
                '}';
    }
}
