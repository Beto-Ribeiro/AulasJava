 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

/**
 *
 * @author aluno
 */
public class ListaEncadeada {
    private NoLista head;
    private NoLista tail;
    private NoLista no;

    public ListaEncadeada() {
        this.head = null;
        this.tail = null;
    }
    
    public void inserirFinal(NoLista novo){
        if (head == null){
            head = novo;
            tail = novo;
        } else {
            tail.setProximo(novo);
            tail = novo;
        }
    } 
    
    public void inserirComeco(NoLista novo){
        if (head == null){
            head = novo;
            tail = novo;
        } else {
            novo.setProximo(head);
            head = novo;
        }
    }

    public void ApagarInicio(){
        NoLista proximo = head.getProximo();
        if(proximo == null ){
            tail = null;
            head = null;
        }

        else{
            head.setDado(null);
            head.setProximo(null);
            head = proximo;
        }

    }

    public void ApagarFinal(){
        NoLista anterior = head;
        NoLista proximo = anterior.getProximo();
        if(head == null){
            tail = null;
            head = null;
        }
        else{
            while( proximo != tail){
                anterior = proximo;
                proximo = anterior.getProximo();
            }

            tail = anterior;
            anterior.setProximo(null);
        }
    }
    
    @Override
    public String toString() {
        return "ListaEncadeada {" + "head=" + head + ", tail=" + tail + '}';
    }

    public NoLista getHead() {
        return head;
    }

    public NoLista getTail() {
        return tail;
    }
    
    
    
}
