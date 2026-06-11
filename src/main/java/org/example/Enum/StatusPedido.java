package org.example.Enum;

public enum StatusPedido {

    PENDENTE(1, "PENDENTE"),
    ENTREGUE(2, "ENTREGUE"),
    CANCELADO(3, "CANCELADO");

    private final int codigo;
    private final String descricao;

    StatusPedido(int codigo, String descricao){

        this.codigo = codigo;
        this.descricao = descricao;

    }

    public int getCodigo() {

        return codigo;
    }

    public String getDescricao(){

        return descricao;
    }

    public static StatusPedido fromDesc (String descricao){
        if (descricao == null) {

            return null;
        }
        for(StatusPedido status : StatusPedido.values()){
            
            if(status.getDescricao().equalsIgnoreCase(descricao.trim())){

                return status;
            }
        }
        return null;
    }
}