-- Permisos declarados en los archivos .security.ts del administrador.
-- Usa la secuencia existente; inserta los codigos faltantes y actualiza las descripciones existentes.
BEGIN;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'ASIGNACION_OBRA_CONTRATISTA_CREATE', 'Crear asignación de contratista y rubro en obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'ASIGNACION_OBRA_CONTRATISTA_DELETE', 'Eliminar asignación de contratista y rubro en obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'ASIGNACION_OBRA_CONTRATISTA_READ', 'Consultar asignación de contratista y rubro en obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'ASIGNACION_OBRA_CONTRATISTA_UPDATE', 'Actualizar asignación de contratista y rubro en obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CLIENTE_CREATE', 'Crear cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CLIENTE_DELETE', 'Eliminar cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CLIENTE_READ', 'Consultar cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CLIENTE_UPDATE', 'Actualizar cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CONTRATISTA_CREATE', 'Crear contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CONTRATISTA_DELETE', 'Eliminar contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CONTRATISTA_READ', 'Consultar contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'CONTRATISTA_UPDATE', 'Actualizar contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'LOCAL_CREATE', 'Crear local')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'LOCAL_DELETE', 'Eliminar local')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'LOCAL_READ', 'Consultar local')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'LOCAL_UPDATE', 'Actualizar local')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'NIVEL_CREATE', 'Crear nivel')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'NIVEL_DELETE', 'Eliminar nivel')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'NIVEL_READ', 'Consultar nivel')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'NIVEL_UPDATE', 'Actualizar nivel')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBRA_CREATE', 'Crear obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBRA_DELETE', 'Eliminar obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBRA_READ', 'Consultar obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBRA_UPDATE', 'Actualizar obra')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBSERVACION_CREATE', 'Crear observación')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBSERVACION_DELETE', 'Eliminar observación')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBSERVACION_READ', 'Consultar observación')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'OBSERVACION_UPDATE', 'Actualizar observación')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'PERMISOS_CREATE', 'Crear permisos')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'PERMISOS_DELETE', 'Eliminar permisos')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'PERMISOS_READ', 'Consultar permisos')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'PERMISOS_UPDATE', 'Actualizar permisos')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'RUBRO_CREATE', 'Crear rubro')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'RUBRO_DELETE', 'Eliminar rubro')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'RUBRO_READ', 'Consultar rubro')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'RUBRO_UPDATE', 'Actualizar rubro')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SECTOR_CREATE', 'Crear sector')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SECTOR_DELETE', 'Eliminar sector')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SECTOR_READ', 'Consultar sector')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SECTOR_UPDATE', 'Actualizar sector')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_CREATE', 'Crear grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_DELETE', 'Eliminar grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_PERMISO_CREATE', 'Crear permisos del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_PERMISO_DELETE', 'Eliminar permisos del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_PERMISO_READ', 'Consultar permisos del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_PERMISO_UPDATE', 'Actualizar permisos del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_READ', 'Consultar grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_UPDATE', 'Actualizar grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_USUARIO_CREATE', 'Crear usuarios del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_USUARIO_DELETE', 'Eliminar usuarios del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_USUARIO_READ', 'Consultar usuarios del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'SEGURIDAD_GRUPO_USUARIO_UPDATE', 'Actualizar usuarios del grupo de seguridad')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIOS_CREATE', 'Crear usuarios')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIOS_DELETE', 'Eliminar usuarios')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIOS_READ', 'Consultar usuarios')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIOS_UPDATE', 'Actualizar usuarios')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_AZIMUT_CREATE', 'Crear usuario Azimut')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_AZIMUT_DELETE', 'Eliminar usuario Azimut')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_AZIMUT_READ', 'Consultar usuario Azimut')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_AZIMUT_UPDATE', 'Actualizar usuario Azimut')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CLIENTE_CREATE', 'Crear usuario cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CLIENTE_DELETE', 'Eliminar usuario cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CLIENTE_READ', 'Consultar usuario cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CLIENTE_UPDATE', 'Actualizar usuario cliente')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CONTRATISTA_CREATE', 'Crear usuario contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CONTRATISTA_DELETE', 'Eliminar usuario contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CONTRATISTA_READ', 'Consultar usuario contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'USUARIO_CONTRATISTA_UPDATE', 'Actualizar usuario contratista')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'VISITA_CREATE', 'Crear visita')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'VISITA_DELETE', 'Eliminar visita')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'VISITA_READ', 'Consultar visita')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

INSERT INTO public.seg_permiso (id_seg_permiso, activo, codigo, descripcion)
VALUES (nextval('public.seg_permiso_seq'), false, 'VISITA_UPDATE', 'Actualizar visita')
ON CONFLICT (codigo) DO UPDATE SET descripcion = EXCLUDED.descripcion;

COMMIT;

