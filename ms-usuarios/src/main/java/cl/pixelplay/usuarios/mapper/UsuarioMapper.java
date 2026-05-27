package cl.pixelplay.usuarios.mapper;

import cl.pixelplay.usuarios.dto.UsuarioDTO;
import cl.pixelplay.usuarios.entity.Usuario;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario entity) {
        UsuarioDTO dto = new UsuarioDTO();

        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setCorreo(entity.getCorreo());
        dto.setPassword(entity.getPassword());
        dto.setRol(entity.getRol());

        return dto;
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        Usuario entity = new Usuario();

        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setCorreo(dto.getCorreo());
        entity.setPassword(dto.getPassword());
        entity.setRol(dto.getRol());

        return entity;
    }
}
