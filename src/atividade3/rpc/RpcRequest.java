package atividade3.rpc;

import java.io.Serial;
import java.io.Serializable;

/** Mensagem serializável que representa a chamada de um método remoto. */
public class RpcRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String metodo;
    private final Object[] argumentos;

    public RpcRequest(String metodo, Object[] argumentos) {
        this.metodo = metodo;
        this.argumentos = argumentos == null ? new Object[0] : argumentos;
    }

    public String getMetodo() { return metodo; }
    public Object[] getArgumentos() { return argumentos; }
}
