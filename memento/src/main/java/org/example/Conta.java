package org.example;

import java.util.ArrayList;
import java.util.List;

public class Conta {

    private ContaEstado estado;
    private List<ContaEstado> memento = new ArrayList<ContaEstado>();

    public Conta() {
        this.estado = ContaEstadoAtiva.getInstancia();
        this.memento.add(this.estado);
    }

    public ContaEstado getEstado() {
        return estado;
    }

    public void setEstado(ContaEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
    }

    public boolean ativar() {
        return estado.ativar(this);
    }

    public boolean bloquear() {
        return estado.bloquear(this);
    }

    public boolean encerrar() {
        return estado.encerrar(this);
    }

    public boolean especializar() {
        return estado.especializar(this);
    }

    public boolean inativar() {
        return estado.inativar(this);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
    }

    public List<ContaEstado> getEstados() {
        return this.memento;
    }
}
