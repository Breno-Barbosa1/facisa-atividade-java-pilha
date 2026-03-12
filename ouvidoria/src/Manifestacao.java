import java.util.*;

public class Manifestacao {

    private int protocolo;
    private String nome;
    private String relato;

    public Manifestacao() {}

    public Manifestacao(int protocolo, String nome, String relato) {
        this.protocolo = protocolo;
        this.nome = nome;
        this.relato = relato;
    }

    public int getProtocolo() {
        return protocolo;
    }

    public void setProtocolo(int protocolo) {
        this.protocolo = protocolo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRelato() {
        return relato;
    }

    public void setRelato(String relato) {
        this.relato = relato;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Manifestacao that = (Manifestacao) o;
        return getProtocolo() == that.getProtocolo() && Objects.equals(getNome(), that.getNome()) && Objects.equals(getRelato(), that.getRelato());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getProtocolo(), getNome(), getRelato());
    }

    @Override
    public String toString() {
        return "Protocolo: " + protocolo + " | Autor: " + nome + " | Relato: " + relato;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;
        Queue<Manifestacao> listaManifestacoes = new LinkedList<>();

        while (opcao != 6) {
            System.out.print(
                "=== SISTEMA DE OUVIDORIA (FILA) === \n" +
                "1- Listar manifestações: \n" +
                "2- Criar manifestação \n" +
                "3- Atender manifestação \n" +
                "4- Procurar por protocolo \n" +
                "5- Fazer contagem de manifestações restantes \n" +
                "6- Sair \n" +
                "Digite a opção desejada: "
            );

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    if (listaManifestacoes.isEmpty()) {
                        System.out.println("Não existem manifestações cadastradas! \n");
                        break;
                    }
                    listaManifestacoes.forEach(System.out::println);
                    break;

                case 2:
                    try {
                        System.out.print("Digite o número do protocolo: ");
                        int protocolo = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Digite o nome do autor: ");
                        String nome = scanner.nextLine();

                        if (nome != null && nome.matches(".*\\d+.*")) {
                            System.out.println("Números não são permitidos no nome! Tente novamente. \n");
                            break;
                        }

                        System.out.print("Digite o relato: ");
                        String relato = scanner.nextLine();

                        if (protocolo == 0 || nome == null || relato == null) {
                            System.out.println("Por favor, não deixe nenhum campo vazio! \n");
                            break;
                        }

                        Manifestacao novaManifestacao = new Manifestacao(protocolo, nome, relato);
                        listaManifestacoes.add(novaManifestacao);
                        System.out.println("Manifestação adicionada com sucesso! \n");
                        break;

                    } catch (Exception e) {
                        System.out.println("Por favor, verifique os dados! \n");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    if (listaManifestacoes.isEmpty()) {
                        System.out.println("Não existem manifestações cadastradas! \n");
                        break;
                    }

                    Manifestacao manifestacaoAtendida = listaManifestacoes.remove();
                    System.out.println("Manifestação atendida: " + manifestacaoAtendida + "\n");
                    break;

                case 4:
                    if (listaManifestacoes.isEmpty()) {
                        System.out.println("Não existem manifestações cadastradas! \n");
                        break;
                    }

                    try {
                        System.out.print("Digite o protocolo da manifestação: ");
                        int protocolo = scanner.nextInt();
                        scanner.nextLine();

                        Manifestacao manifestacaoEncontrada = null;

                        for (Manifestacao manifestacao : listaManifestacoes) {
                            if (manifestacao.getProtocolo() == protocolo) {
                                manifestacaoEncontrada = manifestacao;
                                break;
                            }
                        }
                        if (manifestacaoEncontrada != null) {
                            System.out.println("Manifestação encontrada! \n" + manifestacaoEncontrada + "\n");
                            break;
                        } else {
                            System.out.println("Protocolo não encontrado! \n");
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println("Por favor, verifique os dados! \n");
                    }
                    break;

                case 5:
                    if (listaManifestacoes.isEmpty()) {
                        System.out.println("Não existem manifestações cadastradas! \n");
                    } else {
                        System.out.println("Número de manifestações: " + listaManifestacoes.size() + "\n");
                    }
                    break;
            }
        }

        System.out.println("Obrigado por usar nosso sistema!");
    }
}
