package com.uniajc.logistics.model;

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
}