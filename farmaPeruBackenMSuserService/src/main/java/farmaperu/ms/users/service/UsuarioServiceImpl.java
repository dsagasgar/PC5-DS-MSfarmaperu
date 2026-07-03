package farmaperu.ms.users.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import farmaperu.ms.users.dto.UsuarioRequest;
import farmaperu.ms.users.dto.UsuarioResponse;
import farmaperu.ms.users.dto.UsuarioUpdateRequest;
import farmaperu.ms.users.model.Usuario;
import farmaperu.ms.users.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<UsuarioResponse> listar() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public UsuarioResponse obtenerPorId(String id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return toResponse(usuario);
    }

    @Override
    public UsuarioResponse obtenerPorEmail(String email) {
        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return toResponse(usuario);
    }

    @Override
    public UsuarioResponse crear(UsuarioRequest request) {

        if(repository.existsByEmail(request.getEmail())){
            throw new RuntimeException("El correo ya existe");
        }

        Usuario usuario = Usuario.builder()
                .id(request.getId())
                .nombre(request.getNombre())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .rol(request.getRol())
                .build();

        repository.save(usuario);

        return toResponse(usuario);
    }

    @Override
    public UsuarioResponse actualizar(String id, UsuarioUpdateRequest request) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setRol(request.getRol());

        repository.save(usuario);

        return toResponse(usuario);
    }

    @Override
    public void eliminar(String id) {

        if(!repository.existsById(id)){
            throw new RuntimeException("Usuario no encontrado");
        }

        repository.deleteById(id);
    }

    private UsuarioResponse toResponse(Usuario usuario){

        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .rol(usuario.getRol())
                .build();
    }
}
