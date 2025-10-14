package com.sorveteria.cloudice.model;

import jakarta.persistence.*;

@Entity  // Diz que isso é uma tabela no banco
@Table(name = "sorvetes")  // Nome da tabela
public class Sorvete {

    @Id  // Chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto incremento
    private Long id;

    @Column(nullable = false, length = 100)
    private String sabor;

    @Column(nullable = false)
    private Double preco;

    @Column(length = 500)
    private String descricao;

    @Column(name = "em_estoque")
    private Boolean emEstoque;

    // Construtores
    public Sorvete() {
    }

    public Sorvete(String sabor, Double preco, String descricao, Boolean emEstoque) {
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

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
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

    @Override
    public String toString() {
        return "Sorvete{" +
                "id=" + id +
                ", sabor='" + sabor + '\'' +
                ", preco=" + preco +
                ", descricao='" + descricao + '\'' +
                ", emEstoque=" + emEstoque +
                '}';
    }
}