import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Evento {
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;
    private List<Usuario> participantes;
    
    public Evento(String nome, String endereco, String categoria, 
                  LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.participantes = new ArrayList<>();
    }
    
    public void adicionarParticipante(Usuario usuario) {
        if (!participantes.contains(usuario)) {
            participantes.add(usuario);
            System.out.println(usuario.getNome() + " foi adicionado ao evento: " + nome);
        } else {
            System.out.println(usuario.getNome() + " já está participando deste evento.");
        }
    }
    
    public void removerParticipante(Usuario usuario) {
        if (participantes.remove(usuario)) {
            System.out.println(usuario.getNome() + " foi removido do evento: " + nome);
        } else {
            System.out.println(usuario.getNome() + " não está participando deste evento.");
        }
    }
    
    public boolean isProximo(int horasLimite) {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime limite = agora.plusHours(horasLimite);
        return horario.isAfter(agora) && horario.isBefore(limite);
    }
    
    public boolean jaOcorreu() {
        return horario.isBefore(LocalDateTime.now());
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public LocalDateTime getHorario() {
        return horario;
    }
    
    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public List<Usuario> getParticipantes() {
        return new ArrayList<>(participantes);
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "\n=== EVENTO ===\n" +
               "Nome: " + nome + "\n" +
               "Categoria: " + categoria + "\n" +
               "Endereço: " + endereco + "\n" +
               "Horário: " + horario.format(formatter) + "\n" +
               "Descrição: " + descricao + "\n" +
               "Participantes: " + participantes.size();
    }
}
