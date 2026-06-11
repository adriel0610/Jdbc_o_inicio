package org.example.Model;

import java.time.LocalDateTime;

public class HistoricoEntrega {
    private int id;
    private int entregaId;
    private LocalDateTime dataEvento;
    private String descricao;

    public HistoricoEntrega(int entregaId, LocalDateTime dataEvento, String descricao) {

        this.entregaId = entregaId;
        this.dataEvento = dataEvento;
        this.descricao = descricao;
        
    }

    public int getId() {

         return id;
         
        }
    public int getEntregaId() { 

        return entregaId;
        
    }
    public LocalDateTime getDataEvento() {

         return dataEvento;
         
        }
    public String getDescricao() {

         return descricao;

         }
}
