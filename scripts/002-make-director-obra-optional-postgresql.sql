-- Permite que una obra no tenga Director de Obra asignado.
ALTER TABLE OBRA
    ALTER COLUMN ID_USR_DIRECTOR DROP NOT NULL;
