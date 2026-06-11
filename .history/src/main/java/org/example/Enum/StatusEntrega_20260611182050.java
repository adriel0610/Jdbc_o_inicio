package org.example.Enum;

public enum StatusEntrega {

    EM_ROTA(1, "EM_ROTA"),
    ENTREGUE(2, "ENTREGUE"),
    ATRASADA(3, "ATRASADA");

    private final int codigo;
    private final String descricao;

    StatusEntrega(int codigo, String descricao){

        this.codigo = codigo;
        this.descricao = descricao;
        
    }

    public int getCodigo() {

        return codigo;

    }

    public String getDescricao(){

        return descricao;

    }

    public static StatusEntrega fromDesc (String descricao){

        if (descricao == null) {

            return null;
        }
        for(StatusEntrega status : StatusEntrega.values()){

            if(status.getDescricao().equalsIgnoreCase(descricao.trim())){

                return status;
            }
        }
        return null;
    }
}