package org.example.Model;

public class Pedido {
    package org.logistica.model;

import java.time.LocalDate;

public class Pedido {

    private int          id;
    private int          clienteId;
    private String       clienteNome;   // preenchido em JOINs
    private LocalDate    dataPedido;
    private double       volumeM3;
    private double       pesoKg;
    private StatusPedido status;

    public Pedido() {}

    public Pedido(int clienteId, LocalDate dataPedido, double volumeM3, double pesoKg) {
        this.clienteId   = clienteId;
        this.dataPedido  = dataPedido;
        this.volumeM3    = volumeM3;
        this.pesoKg      = pesoKg;
        this.status      = StatusPedido.PENDENTE;
    }

    public Pedido(int id, int clienteId, LocalDate dataPedido,
                  double volumeM3, double pesoKg, StatusPedido status) {
        this(clienteId, dataPedido, volumeM3, pesoKg);
        this.id     = id;
        this.status = status;
    }

    public int         getId()                         { return id; }
    public void        setId(int id)                   { this.id = id; }

    public int         getClienteId()                  { return clienteId; }
    public void        setClienteId(int clienteId)     { this.clienteId = clienteId; }

    public String      getClienteNome()                { return clienteNome; }
    public void        setClienteNome(String n)        { this.clienteNome = n; }

    public LocalDate   getDataPedido()                 { return dataPedido; }
    public void        setDataPedido(LocalDate d)      { this.dataPedido = d; }

    public double      getVolumeM3()                   { return volumeM3; }
    public void        setVolumeM3(double v)           { this.volumeM3 = v; }

    public double      getPesoKg()                     { return pesoKg; }
    public void        setPesoKg(double p)             { this.pesoKg = p; }

    public StatusPedido getStatus()                    { return status; }
    public void         setStatus(StatusPedido s)      { this.status = s; }

    @Override
    public String toString() {
        return String.format("[%d] Cliente: %s | Data: %s | %.2f m³ / %.2f kg | %s",
                id, clienteNome != null ? clienteNome : String.valueOf(clienteId),
                dataPedido, volumeM3, pesoKg, status);
    }
}
}
