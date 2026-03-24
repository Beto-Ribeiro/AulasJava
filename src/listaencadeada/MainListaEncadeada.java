/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listaencadeada;

import beans.ListaEncadeada;
import beans.NoLista;
import ponto.Ponto2D;
import ponto.SegReta2D;

/**
 *
 * @author aluno
 */
public class MainListaEncadeada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Ponto2D p01 = new Ponto2D(2,2);
        Ponto2D p02 = new Ponto2D(2,2);
        SegReta2D sr01 = new SegReta2D(p01,p02);
        NoLista no1 = new NoLista(p01);
        NoLista no2 = new NoLista(p02);
        NoLista no3 = new NoLista(sr01);
        NoLista no04 = new NoLista("no04");
        NoLista no05 = new NoLista(p01);
        NoLista no06 = new NoLista(p02);
        

        ListaEncadeada list = new ListaEncadeada();
        list.inserirFinal(no1);
        list.inserirFinal(no2);
        list.inserirFinal(no3);
        list.inserirComeco(no04);
        list.inserirFinal(no05);
        list.inserirFinal(no06);

        list.ApagarInicio();
        list.ApagarFinal();


        System.out.println(list);
        System.out.println("Humberto Araujo Ribeiro Neto, 2804:389:10da:b7cf:a7d2:6293:7783:2c4d");

    }
    
}
