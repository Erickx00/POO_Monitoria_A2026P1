package A8_serializacao_08;

import java.io.*;

/**
 * Utilitário genérico para serializar e desserializar qualquer objeto Serializable.
 * Usa Generics para manter o tipo correto sem necessidade de cast no código cliente.
 */
public class SerializacaoUtil {

    /**
     * Salva um objeto serializável em um arquivo.
     *
     * @param objeto  O objeto a ser serializado (deve implementar Serializable)
     * @param caminho Caminho do arquivo de destino (ex: "pedido.ser")
     * @throws IOException se ocorrer erro de I/O
     */
    public static <T extends Serializable> void salvar(T objeto, String caminho) throws IOException {
        // try-with-resources: fecha os streams automaticamente
        try (FileOutputStream fos = new FileOutputStream(caminho);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(objeto);
            System.out.println("[SerializacaoUtil] Objeto salvo em: " + caminho);
        }
    }

    /**
     * Carrega um objeto serializado de um arquivo.
     *
     * @param caminho Caminho do arquivo a ser lido
     * @param tipo    Classe do objeto esperado (usado para cast seguro)
     * @return O objeto desserializado
     * @throws IOException            se ocorrer erro de I/O
     * @throws ClassNotFoundException se a classe do objeto não for encontrada
     */
    @SuppressWarnings("unchecked")
    public static <T extends Serializable> T carregar(String caminho, Class<T> tipo)
            throws IOException, ClassNotFoundException {

        try (FileInputStream fis = new FileInputStream(caminho);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            T objeto = (T) ois.readObject();
            System.out.println("[SerializacaoUtil] Objeto carregado de: " + caminho);
            return objeto;
        }
    }

    /**
     * Verifica se um arquivo de serialização existe.
     */
    public static boolean arquivoExiste(String caminho) {
        return new File(caminho).exists();
    }
}
