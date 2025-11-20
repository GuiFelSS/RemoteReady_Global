package br.com.remoteready.service;

import br.com.remoteready.model.Certificado;
import br.com.remoteready.repository.CertificadoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CertificadoServiceTest {

    @InjectMocks
    private CertificadoService certificadoService;

    @Mock
    private CertificadoRepository certificadoRepository;

    @Mock
    private UserPostService userPostService;

    @Test
    @DisplayName("Não deve gerar certificado se usuário leu menos de 10 posts")
    void naoDeveGerarCertificadoSeNaoElegivel() {
        // Cenário: Usuário leu apenas 5 posts
        Long userId = 1L;
        when(certificadoRepository.findFirstByIdUsuarioOrderByDataEmissaoDesc(userId)).thenReturn(Optional.empty());
        when(userPostService.contarPostsLidosPorUsuario(userId)).thenReturn(5L);

        // Ação e Verificação: Deve lançar exceção
        assertThatThrownBy(() -> certificadoService.gerarCertificadoSeElegivel(userId))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Usuário ainda não elegível");

        // Garante que NENHUM certificado foi salvo
        verify(certificadoRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve gerar certificado se usuário leu 10 ou mais posts")
    void deveGerarCertificadoSeElegivel() {
        // Cenário: Usuário leu 12 posts
        Long userId = 1L;
        when(certificadoRepository.findFirstByIdUsuarioOrderByDataEmissaoDesc(userId)).thenReturn(Optional.empty());
        when(userPostService.contarPostsLidosPorUsuario(userId)).thenReturn(12L);

        // Mock do salvamento
        Certificado certificadoSalvo = new Certificado();
        certificadoSalvo.setId(100L);
        when(certificadoRepository.save(any(Certificado.class))).thenReturn(certificadoSalvo);

        // Ação
        Certificado resultado = certificadoService.gerarCertificadoSeElegivel(userId);

        // Verificação
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(100L);
        verify(certificadoRepository, times(1)).save(any(Certificado.class));
    }
}