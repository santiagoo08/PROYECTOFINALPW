# PROYECTOFINALPW
FINALMENTE MOTOTODO HA SIDO TERMINADO, PROYECTO FINAL PROGRAMACION WEB APLICATIVO MOTOTODO SPRING BOOT
//para iniciar este proyecto correctamente quemar roles
adecuadamente//
INSERT INTO public.rol(
	 rol_name)
	VALUES ('ROLE_USUARIO'),('ROL_ADMIN');
  -------------------------------------------------------------
//validar si los roles fueron registrados correctamente//
	select * from roles
//quemar bancos
INSERT INTO public.bancos (nombre, plazo_min, plazo_max, tasa)
VALUES 
    ('Banco A', 12, 60, 1.5),
    ('Banco B', 6, 48, 2.0),
    ('Banco C', 24, 72, 1.8);
