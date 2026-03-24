/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

/**
 *
 * @author aluno
 */
public class NoLista {
    private Object dado;
    private NoLista proximo;

    public NoLista(Object dado, NoLista proximo) {
        this.dado = dado;
        this.proximo = proximo;
    }

    public NoLista(Object dado) {
        this.dado = dado;
        this.proximo = null;
    }

    public void setDado(Object dado) {
        this.dado = dado;
    }

    public void setProximo(NoLista proximo) {
        this.proximo = proximo;
    }

    public Object getDado() {
        return dado;
    }

    public NoLista getProximo() {
        return proximo;
    }

    @Override
    public String toString() {
        return "NoLista{" + "dado=" + dado + '}';
    }    
    
}
