import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SistemaEventos {
    private List<Evento> eventos;
    private List<Usuario> usuarios;
    private List<String> categorias;
    private static final String ARQUIVO_EVENTOS = "events.data";
    
    public SistemaEventos() {
        this.eventos = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.categorias = new ArrayList<>();
        inicializarCategorias();
    }
    
    private void inicializarCategorias() {
        categorias.add("Festa");
        categorias.add("Evento Esportivo");
        categorias.add("Show");
        categorias.add("Conferência");
        categorias.add("Workshop");
        categorias.add("Outros");
    }
    
    public void adicionarCategoria(String categoria) {
        if (!categorias.contains(categoria)) {
            categorias.add(categoria);
            System.out.println("Categoria '" + categoria + "' adicionada com sucesso!");
        }
    }
    
    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado: " + usuario.getNome());
    }
    
    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
        System.out.println("Evento cadastrado: " + evento.getNome());
    }
    
    public List<Evento> listarEventos() {
        return new ArrayList<>(eventos);
    }
    
    public List<Evento> listarEventosPorCategoria(String categoria) {
        return eventos.stream()
                .filter(e -> e.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }
    
    public void participarEvento(Usuario usuario, Evento evento) {
        evento.adicionarParticipante(usuario);
    }
    
    public void cancelarParticipacao(Usuario usuario, Evento evento) {
        evento.removerParticipante(usuario);
    }
    
    public List<Evento> visualizarEventosDoUsuario(Usuario usuario) {
        return eventos.stream()
                .filter(e -> e.getParticipantes().contains(usuario))
                .collect(Collectors.toList());
    }
    
    public List<Evento> listarEventosProximos(int horas) {
        return eventos.stream()
                .filter(e -> e.isProximo(horas))
                .sorted((e1, e2) -> e1.getHorario().compareTo(e2.getHorario()))
                .collect(Collectors.toList());
    }
    
    public List<Evento> listarEventosJaOcorridos() {
        return eventos.stream()
                .filter(Evento::jaOcorreu)
                .sorted((e1, e2) -> e2.getHorario().compareTo(e1.getHorario()))
                .collect(Collectors.toList());
    }
    
    public void salvarEventos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARQUIVO_EVENTOS))) {
            
            List<String> linhas = new ArrayList<>();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (Evento evento : eventos) {
                StringBuilder sb = new StringBuilder();
                sb.append("EVENTO: ").append(evento.getNome()).append("\n");
                sb.append("Categoria: ").append(evento.getCategoria()).append("\n");
                sb.append("Endereço: ").append(evento.getEndereco()).append("\n");
                sb.append("Horário: ").append(evento.getHorario().format(formatter)).append("\n");
                sb.append("Descrição: ").append(evento.getDescricao()).append("\n");
                sb.append("Participantes: ").append(evento.getParticipantes().size()).append("\n");
                
                for (Usuario participante : evento.getParticipantes()) {
                    sb.append("  - ").append(participante.getNome()).append("\n");
                }
                sb.append("---\n");
                linhas.add(sb.toString());
            }
            
            // Salvando em arquivo de texto
            try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO_EVENTOS))) {
                for (String linha : linhas) {
                    writer.write(linha);
                }
                System.out.println("\nEventos salvos com sucesso em: " + ARQUIVO_EVENTOS);
            }
            
        } catch (IOException e) {
            System.err.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }
    
    public void carregarEventos() {
        File arquivo = new File(ARQUIVO_EVENTOS);
        if (arquivo.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
                System.out.println("\nEventos carregados de: " + ARQUIVO_EVENTOS);
                String linha;
                while ((linha = reader.readLine()) != null) {
                    System.out.println(linha);
                }
            } catch (IOException e) {
                System.err.println("Erro ao carregar eventos: " + e.getMessage());
            }
        } else {
            System.out.println("Arquivo de eventos não encontrado.");
        }
    }
    
    public List<String> getCategorias() {
        return new ArrayList<>(categorias);
    }
    
    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }
}
