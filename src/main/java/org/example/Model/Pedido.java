package org.example.Model;

import java.time.LocalDateTime;
import org.example.Enum.StatusPedido;

public class Pedido {
    private int id;
    private int clienteId;
    private LocalDateTime dataPedido;
    private double volumeM3;
    private double pesoKg;
    private StatusPedido status;

    public Pedido(int clienteId, LocalDateTime dataPedido, double volumeM3, double pesoKg, StatusPedido status) {

        this.clienteId = clienteId;
        this.dataPedido = dataPedido;
        this.volumeM3 = volumeM3;
        this.pesoKg = pesoKg;
        this.status = status;

    }

    public int getId() {

        return id;

    }

    public void setId(int id) {

        this.id = id;

    }

    public int getClienteId() {

        return clienteId;

    }

    public void setClienteId(int clienteId) {

        this.clienteId = clienteId;

    }

    public LocalDateTime getDataPedido() {

        return dataPedido;

    }

    public void setDataPedido(LocalDateTime dataPedido) {

        this.dataPedido = dataPedido;

    }

    public double getVolumeM3() {

        return volumeM3;

    }

    public void setVolumeM3(double volumeM3) {

        this.volumeM3 = volumeM3;

    }

    public double getPesoKg() {

        return pesoKg;

    }

    public void setPesoKg(double pesoKg) {

        this.pesoKg = pesoKg;

    }

    public StatusPedido getStatus() {

        return status;

    }

    public void setStatus(StatusPedido status) {

        this.status = status;

    }
}