package tn.esprit.spring.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.spring.control.UserRestControl;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock UserRepository repository;
    @InjectMocks UserServiceImpl service;

    @Test
    void crud() {
        User user = mock(User.class);
        when(repository.findAll()).thenReturn(Collections.singletonList(user));
        when(repository.save(user)).thenReturn(user);
        when(repository.findById(1L)).thenReturn(Optional.of(user));

        assertEquals(1, service.retrieveAllUsers().size());
        assertSame(user, service.addUser(user));
        assertSame(user, service.updateUser(user));
        assertSame(user, service.retrieveUser("1"));
        service.deleteUser("1");
        verify(repository).deleteById(1L);
    }

    @Test
void controller() {
        IUserService mockService = mock(IUserService.class);
        UserRestControl control = new UserRestControl(mockService);
        User user = mock(User.class);
        when(mockService.addUser(any(User.class))).thenReturn(user);
        when(mockService.updateUser(any(User.class))).thenReturn(user);
        when(mockService.retrieveUser("1")).thenReturn(user);

        tn.esprit.spring.dto.UserDto dto = new tn.esprit.spring.dto.UserDto();
        dto.setId(1L);
        dto.setFirstName("A");
        dto.setLastName("B");
        dto.setDateNaissance(new java.util.Date());
        dto.setRole(tn.esprit.spring.entities.Role.INGENIEUR);

        assertTrue(control.retrieveAllUsers().isEmpty());
        assertSame(user, control.addUser(dto));
        assertSame(user, control.updateUser(dto));
        assertSame(user, control.retrieveUser("1"));
        control.removeUser("1");
        verify(mockService).deleteUser("1");
    }
}
