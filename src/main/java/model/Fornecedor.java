/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.List;

/**
 *Essa classe mapeia a tabela fornecedor no banco de dados
 * Aqui etão os nomes das colunas e seu getters e setters
 * @author Eduardo
 */
@Entity
@Table(name = "fornecedor")
public class Fornecedor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idFornecedor")
    private Long id;
    
    @Column(name = "nome", length = 100, nullable = false)
    private String nome;

    @Column(name = "contato", length = 20)
    private String contato;
    
    // Novo campo para o endereço
    @Column(name = "endereco", length = 255)
    private String endereco;
    
    @OneToMany(mappedBy = "fornecedor")
    private List<Produto> produtos;

    public Fornecedor() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    // Getter e Setter para o novo campo de endereço
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
    
    /**
     * Sobrescreve o método toString() para retornar o nome do fornecedor,
     * garantindo que o JComboBox exiba o nome em vez do endereço de memória do objeto.
     *
     * @return O nome do fornecedor.
     */
    @Override
    public String toString() {
        return this.nome;
    }
}