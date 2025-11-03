-- Inserir Médicos
INSERT INTO TBL_DOCTOR (name, specialty) VALUES ('Dr. João Silva', 'Cardiologia');
INSERT INTO TBL_DOCTOR (name, specialty) VALUES ('Dra. Ana Costa', 'Pediatria');

-- Inserir Pacientes
-- Paciente 1: Atendido por Dr. João Silva (ID 1)
INSERT INTO TBL_PATIENT (name, age, doctor_id) VALUES ('Carlos Souza', 45, 1);
-- Paciente 2: Atendido por Dra. Ana Costa (ID 2)
INSERT INTO TBL_PATIENT (name, age, doctor_id) VALUES ('Mariana Lima', 8, 2);

-- Inserir Doenças
INSERT INTO TBL_DISEASE (name, description) VALUES ('Hipertensão', 'Pressão arterial elevada'); -- ID 1
INSERT INTO TBL_DISEASE (name, description) VALUES ('Diabetes Tipo 2', 'Nível de açúcar no sangue elevado'); -- ID 2
INSERT INTO TBL_DISEASE (name, description) VALUES ('Asma', 'Doença inflamatória das vias aéreas'); -- ID 3

-- Relacionamento Paciente-Doença (ManyToMany)
-- Paciente 1 (Carlos) tem Hipertensão (1) e Diabetes (2)
INSERT INTO PATIENT_DISEASE (patient_id, disease_id) VALUES (1, 1);
INSERT INTO PATIENT_DISEASE (patient_id, disease_id) VALUES (1, 2);
-- Paciente 2 (Mariana) tem Asma (3)
INSERT INTO PATIENT_DISEASE (patient_id, disease_id) VALUES (2, 3);