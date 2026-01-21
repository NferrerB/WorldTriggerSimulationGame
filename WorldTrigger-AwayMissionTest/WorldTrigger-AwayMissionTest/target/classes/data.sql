INSERT INTO Unit_Type (name,movilidad,trion,ataque,defensa,evasion,soporte,tecnica )
VALUES ('Osamu',13,2,3,4,4,5,6);


INSERT INTO TRIGGER (name, description )
VALUES ('Raygust','Escudo espada transformable');

INSERT INTO HABILIDAD (name, description )
VALUES ('Pericia con Raygust','De encontrarse un trigger Raygust dentro del conjunto de triggers, el parámetro de movilidad aumenta en dos puntos.');


INSERT INTO UNIDAD (code, Type_name,x,y) values(11,'Osamu',0,0);

INSERT INTO UNIDAD (code, Type_name,x,y) values(12,'Osamu',1,1);