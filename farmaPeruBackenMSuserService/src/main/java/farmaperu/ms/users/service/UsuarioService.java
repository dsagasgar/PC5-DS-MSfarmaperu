package farmaperu.ms.users.service;

import java.util.List;

import farmaperu.ms.users.dto.UsuarioRequest;
import farmaperu.ms.users.dto.UsuarioResponse;
import farmaperu.ms.users.dto.UsuarioUpdateRequest;

public interface UsuarioService {

    List<UsuarioResponse> listar();

    UsuarioResponse obtenerPorId(String id);

    UsuarioResponse obtenerPorEmail(String email);

    UsuarioResponse crear(UsuarioRequest request);

    UsuarioResponse actualizar(String id, UsuarioUpdateRequest request);

    void eliminar(String id);

}
