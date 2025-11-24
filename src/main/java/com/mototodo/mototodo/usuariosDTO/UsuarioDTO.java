package com.mototodo.mototodo.usuariosDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

	private Long userId;
	
	private String userName;

	private String password;
	
	private Long rolId;
}
