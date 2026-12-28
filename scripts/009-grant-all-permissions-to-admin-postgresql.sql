-- Asigna todos los permisos existentes al perfil Administrador.
-- Omite las relaciones perfil-permiso que ya existan.
BEGIN;

INSERT INTO public.seg_perfil_permiso (id_seg_perfil, id_seg_permiso)
SELECT perfil.id_seg_perfil, permiso.id_seg_permiso
FROM public.seg_perfil perfil
CROSS JOIN public.seg_permiso permiso
WHERE perfil.nombre = 'Administrador'
  AND NOT EXISTS (
      SELECT 1
      FROM public.seg_perfil_permiso asignacion
      WHERE asignacion.id_seg_perfil = perfil.id_seg_perfil
        AND asignacion.id_seg_permiso = permiso.id_seg_permiso
  );

COMMIT;
