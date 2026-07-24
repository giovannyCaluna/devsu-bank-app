package com.devsu.hackerearth.backend.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;
import com.devsu.hackerearth.backend.client.service.ClientServiceImpl;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    @Test
    void createShouldMapAndReturnClientDto() {
        ClientDto input = new ClientDto(null, "12345678", "Alice", "secret", "F", 30, "Main Street", "12345", true);

        when(clientRepository.save(any(Client.class))).thenAnswer(invocation -> {
            Client client = invocation.getArgument(0);
            client.setId(1L);
            return client;
        });

        ClientDto result = clientService.create(input);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getDni()).isEqualTo("12345678");
        assertThat(result.getName()).isEqualTo("Alice");
        assertThat(result.getPassword()).isEqualTo("secret");
        assertThat(result.getIsActive()).isTrue();
    }
}
