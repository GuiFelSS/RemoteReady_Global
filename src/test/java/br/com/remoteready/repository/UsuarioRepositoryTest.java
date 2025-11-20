package br.com.remoteready.repository;

import br.com.remoteready.model.BlogPost;
import br.com.remoteready.model.UserPost;
import br.com.remoteready.model.Usuario;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class UserPostRepositoryTest {

    @Autowired
    private UserPostRepository userPostRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BlogPostRepository blogPostRepository;

    @Test
    @DisplayName("Deve contar corretamente a quantidade de posts com status READ")
    void deveContarPostsLidos() {
        // 1. Criar Usuário e Post
        Usuario usuario = usuarioRepository.save(new Usuario("Jovem Teste", "jovem@teste.com", "123", "USER", LocalDateTime.now()));
        BlogPost post1 = blogPostRepository.save(new BlogPost("Post 1", "Desc", "url", "Tag", LocalDateTime.now()));
        BlogPost post2 = blogPostRepository.save(new BlogPost("Post 2", "Desc", "url", "Tag", LocalDateTime.now()));

        // 2. Criar registros de leitura (UserPost)
        // Post 1 lido
        userPostRepository.save(new UserPost(usuario, post1, "READ", LocalDateTime.now()));
        // Post 2 lido
        userPostRepository.save(new UserPost(usuario, post2, "READ", LocalDateTime.now()));

        // 3. Executar a contagem
        long qtdLidos = userPostRepository.countByUsuarioIdAndStatus(usuario.getId(), "READ");

        // 4. Verificar
        assertThat(qtdLidos).isEqualTo(2);
    }
}