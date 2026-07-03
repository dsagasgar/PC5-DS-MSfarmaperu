package farmaperu.ms.users.dto;

import farmaperu.ms.users.model.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponse {

    private String id;

    private String nombre;

    private String email;

    private Rol rol;
}
