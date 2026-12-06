package atividade3.rpc;

import java.io.Serial;
import java.io.Serializable;

/** Resposta serializável com o retorno ou a descrição do erro remoto. */
public class RpcResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Object resultado;
    private final String erro;

    private RpcResponse(Object resultado, String erro) {
        this.resultado = resultado;
        this.erro = erro;
    }

    public static RpcResponse sucesso(Object resultado) {
        return new RpcResponse(resultado, null);
    }

    public static RpcResponse falha(String erro) {
        return new RpcResponse(null, erro);
    }

    public Object getResultado() { return resultado; }
    public String getErro() { return erro; }
    public boolean ocorreuErro() { return erro != null; }
}
