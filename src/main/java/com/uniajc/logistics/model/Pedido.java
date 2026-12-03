package com.uniajc.logistics.model;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.observer.PedidoObserver;
import com.uniajc.logistics.state.EstadoPedido;
import com.uniajc.logistics.state.EstadoPendiente;
import com.uniajc.logistics.strategy.EnvioEstandar;
import com.uniajc.logistics.strategy.EstrategiaEnvio;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String id;
    private String cliente;
    private String destino;
    private double montoBase;
    private double pesoKg;
    private boolean stockDisponible;
    private boolean clienteConHistorial;
    private boolean zonaCoberturaValida;
    private boolean aprobado;
    private String motivoRechazo;
    private EstrategiaEnvio estrategiaEnvio;
    private EstadoPedido estadoActual;
    private List<PedidoObserver> observadores;

    public Pedido(String id, String cliente, String destino, double montoBase, double pesoKg,
                  boolean stockDisponible, boolean clienteConHistorial, boolean zonaCoberturaValida) {
        this.id = id;
        this.cliente = cliente;
        this.destino = destino;
        this.montoBase = montoBase;
        this.pesoKg = pesoKg;
        this.stockDisponible = stockDisponible;
        this.clienteConHistorial = clienteConHistorial;
        this.zonaCoberturaValida = zonaCoberturaValida;
        this.aprobado = false;
        this.motivoRechazo = "";
        this.estrategiaEnvio = new EnvioEstandar();
        this.estadoActual = new EstadoPendiente();
        this.observadores = new ArrayList<>();
    }

    public void registrarObserver(PedidoObserver observer) {
        if (observer == null) {
            throw new PedidoException("El observador no puede ser nulo.");
        }
        this.observadores.add(observer);
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            throw new PedidoException("El nuevo estado no puede ser nulo.");
        }
        EstadoPedido estadoAnterior = this.estadoActual;
        this.estadoActual = nuevoEstado;
        notificarObservadores(estadoAnterior, nuevoEstado);
    }

    private void notificarObservadores(EstadoPedido estadoAnterior, EstadoPedido estadoNuevo) {
        for (PedidoObserver observer : observadores) {
            observer.actualizar(this, estadoAnterior, estadoNuevo);
        }
    }

    public void pagar() {
        this.estadoActual.pagar(this);
    }

    public void preparar() {
        this.estadoActual.preparar(this);
    }

    public void enviar() {
        this.estadoActual.enviar(this);
    }

    public void entregar() {
        this.estadoActual.entregar(this);
    }

    public void cancelar() {
        this.estadoActual.cancelar(this);
    }

    public void setEstrategiaEnvio(EstrategiaEnvio estrategiaEnvio) {
        if (estrategiaEnvio == null) {
            throw new PedidoException("La estrategia de envío no puede ser nula.");
        }
        this.estrategiaEnvio = estrategiaEnvio;
    }

    public double calcularCostoEnvio() {
        return this.estrategiaEnvio.calcularCostoEnvio(this);
    }

    public double calcularTotal() {
        return this.montoBase + calcularCostoEnvio();
    }

    public void aprobar() {
        this.aprobado = true;
        this.motivoRechazo = "";
    }

    public void rechazar(String motivo) {
        this.aprobado = false;
        this.motivoRechazo = motivo;
    }

    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public String getDestino() { return destino; }
    public double getMontoBase() { return montoBase; }
    public double getPesoKg() { return pesoKg; }
    public boolean isStockDisponible() { return stockDisponible; }
    public boolean isClienteConHistorial() { return clienteConHistorial; }
    public boolean isZonaCoberturaValida() { return zonaCoberturaValida; }
    public boolean isAprobado() { return aprobado; }
    public String getMotivoRechazo() { return motivoRechazo; }
    public EstrategiaEnvio getEstrategiaEnvio() { return estrategiaEnvio; }
    public EstadoPedido getEstadoActual() { return estadoActual; }
}