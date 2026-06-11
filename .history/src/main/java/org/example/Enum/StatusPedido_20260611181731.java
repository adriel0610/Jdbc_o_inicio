package org.example.Enum;

public enum StatusPedido {
    public enum StatusPedido {

    PENDENTE(1, "PENDENTE"),
    ENTREGUE(2, "Entregue"),
    CANCELADO(3,"Cancelado");

    private int codigo;
    private String descricao;

    private StatusPedido(int codigo, String descricao){
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao(){
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public static StatusPedido fromDesc (String descricao){
        for(StatusPedido status : StatusPedido.values()){
            if(status.getDescricao().equals(descricao)){
                return status;
            }
        }
        return null;
    }

}

