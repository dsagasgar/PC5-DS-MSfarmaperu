package farmaperu.ms.users.dto;

import farmaperu.ms.users.model.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioUpdateRequest {

    private String nombre;

    private String email;

    private Rol rol;
}
