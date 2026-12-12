-- Ejecutar luego de iniciar la aplicación una vez (tablas JPA creadas).
INSERT INTO clientes (nombre, documento, correo, tipo) VALUES
('Cliente 01','DOC0001','c01@example.test','CORPORATIVO'),('Cliente 02','DOC0002','c02@example.test','REGULAR'),('Cliente 03','DOC0003','c03@example.test','CORPORATIVO'),('Cliente 04','DOC0004','c04@example.test','REGULAR'),('Cliente 05','DOC0005','c05@example.test','CORPORATIVO'),('Cliente 06','DOC0006','c06@example.test','REGULAR'),('Cliente 07','DOC0007','c07@example.test','CORPORATIVO'),('Cliente 08','DOC0008','c08@example.test','REGULAR'),('Cliente 09','DOC0009','c09@example.test','REGULAR'),('Cliente 10','DOC0010','c10@example.test','REGULAR'),('Cliente 11','DOC0011','c11@example.test','REGULAR'),('Cliente 12','DOC0012','c12@example.test','REGULAR');
INSERT INTO tecnicos (nombre, especialidad, activo) VALUES ('Ana Software','SOFTWARE',1),('Bruno Hardware','HARDWARE',1),('Carla Ambas','AMBAS',1),('Diego Software','SOFTWARE',1),('Eva Hardware','HARDWARE',1),('Fabio Inactivo','AMBAS',0);
-- Solicitudes e historiales coherentes. Cada bloque de diez corresponde a un estado.
DELIMITER $$
CREATE PROCEDURE cargar_solicitudes_demo()
BEGIN
 DECLARE i INT DEFAULT 1; DECLARE grp INT; DECLARE estado_actual VARCHAR(20); DECLARE tipo_actual VARCHAR(20); DECLARE prio VARCHAR(20); DECLARE cant INT; DECLARE cliente_id INT; DECLARE tecnico_id INT; DECLARE solicitud_id BIGINT; DECLARE base DECIMAL(12,2); DECLARE pct DECIMAL(5,2); DECLARE urg DECIMAL(12,2); DECLARE total DECIMAL(12,2);
 WHILE i <= 60 DO
  SET grp=FLOOR((i-1)/10); SET tipo_actual=IF(MOD(i,2)=0,'SOFTWARE','HARDWARE'); SET prio=IF(MOD(i,3)=0,'URGENTE',IF(MOD(i,7)=0,'CRITICA','NORMAL')); SET cant=1+MOD(i-1,10); SET cliente_id=1+MOD(i-1,12); SET tecnico_id=IF(tipo_actual='SOFTWARE',CASE MOD(i,3) WHEN 0 THEN 4 WHEN 1 THEN 1 ELSE 3 END,CASE MOD(i,3) WHEN 0 THEN 5 WHEN 1 THEN 2 ELSE 3 END);
  SET estado_actual=CASE grp WHEN 0 THEN 'REGISTRADA' WHEN 1 THEN 'ASIGNADA' WHEN 2 THEN 'EN_ATENCION' WHEN 3 THEN 'EN_ESPERA' WHEN 4 THEN 'RESUELTA' ELSE 'CANCELADA' END;
  SET base=cant*IF(tipo_actual='SOFTWARE',60,100); SET pct=CASE WHEN cant>=6 THEN 0.15 WHEN cant>=3 THEN 0.10 ELSE 0 END; SET urg=CASE prio WHEN 'URGENTE' THEN 30 WHEN 'CRITICA' THEN 70 ELSE 0 END;
  SET total=ROUND((base-base*pct-IF((cliente_id IN (1,3,5,7)),(base-base*pct)*0.05,0)+urg),2);
  INSERT INTO solicitudes(codigo,cliente_id,tecnico_id,tipo,equipos,prioridad,costo_total,estado,fecha_registro,version) VALUES(CONCAT('DEMO-',LPAD(i,3,'0')),cliente_id,IF(grp=0 OR grp=5,NULL,tecnico_id),tipo_actual,cant,prio,total,estado_actual,DATE_SUB(NOW(),INTERVAL i DAY),0);
  SET solicitud_id=LAST_INSERT_ID();
  IF grp=0 THEN INSERT INTO historial_estado(solicitud_id,estado_anterior,estado_nuevo,detalle,fecha_cambio) VALUES(solicitud_id,NULL,'REGISTRADA','Registro de demostración',DATE_SUB(NOW(),INTERVAL i DAY)); END IF;
  IF grp=1 THEN INSERT INTO historial_estado(solicitud_id,estado_anterior,estado_nuevo,detalle,fecha_cambio) VALUES(solicitud_id,NULL,'REGISTRADA','Registro',DATE_SUB(NOW(),INTERVAL i DAY)),(solicitud_id,'REGISTRADA','ASIGNADA','Técnico compatible',DATE_SUB(NOW(),INTERVAL (i-1) DAY)); END IF;
  IF grp=2 THEN INSERT INTO historial_estado(solicitud_id,estado_anterior,estado_nuevo,detalle,fecha_cambio) VALUES(solicitud_id,NULL,'REGISTRADA','Registro',DATE_SUB(NOW(),INTERVAL i DAY)),(solicitud_id,'REGISTRADA','ASIGNADA','Técnico compatible',DATE_SUB(NOW(),INTERVAL (i-2) DAY)),(solicitud_id,'ASIGNADA','EN_ATENCION','Inicio de atención',DATE_SUB(NOW(),INTERVAL (i-1) DAY)); END IF;
  IF grp=3 THEN INSERT INTO historial_estado(solicitud_id,estado_anterior,estado_nuevo,detalle,fecha_cambio) VALUES(solicitud_id,NULL,'REGISTRADA','Registro',DATE_SUB(NOW(),INTERVAL i DAY)),(solicitud_id,'REGISTRADA','ASIGNADA','Técnico compatible',DATE_SUB(NOW(),INTERVAL (i-3) DAY)),(solicitud_id,'ASIGNADA','EN_ATENCION','Inicio',DATE_SUB(NOW(),INTERVAL (i-2) DAY)),(solicitud_id,'EN_ATENCION','EN_ESPERA','Pendiente de información',DATE_SUB(NOW(),INTERVAL (i-1) DAY)); END IF;
  IF grp=4 THEN INSERT INTO historial_estado(solicitud_id,estado_anterior,estado_nuevo,detalle,fecha_cambio) VALUES(solicitud_id,NULL,'REGISTRADA','Registro',DATE_SUB(NOW(),INTERVAL i DAY)),(solicitud_id,'REGISTRADA','ASIGNADA','Técnico compatible',DATE_SUB(NOW(),INTERVAL (i-4) DAY)),(solicitud_id,'ASIGNADA','EN_ATENCION','Inicio',DATE_SUB(NOW(),INTERVAL (i-3) DAY)),(solicitud_id,'EN_ATENCION','RESUELTA','Diagnóstico y solución',DATE_SUB(NOW(),INTERVAL (i-1) DAY)); END IF;
  IF grp=5 THEN INSERT INTO historial_estado(solicitud_id,estado_anterior,estado_nuevo,detalle,fecha_cambio) VALUES(solicitud_id,NULL,'REGISTRADA','Registro',DATE_SUB(NOW(),INTERVAL i DAY)),(solicitud_id,'REGISTRADA','CANCELADA','Cancelación de demostración',DATE_SUB(NOW(),INTERVAL (i-1) DAY)); END IF;
  SET i=i+1;
 END WHILE;
END$$
DELIMITER ;
CALL cargar_solicitudes_demo();
DROP PROCEDURE cargar_solicitudes_demo;
