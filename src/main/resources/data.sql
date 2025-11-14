INSERT INTO competencias (id, nome, categoria, descricao) VALUES
  (1, 'Inteligencia Artificial', 'Tecnologia', 'Uso critico de IA generativa para acelerar inovacoes sustentaveis'),
  (2, 'Ciencia de Dados', 'Tecnologia', 'Coleta, limpeza e leitura etica de dados em ambientes complexos'),
  (3, 'Empatia Digital', 'Humanas', 'Praticas humanizadas para liderar times remotos e inclusivos'),
  (4, 'Colaboracao Global', 'Humanas', 'Gestao de projetos distribuidos alinhados aos ODS');

INSERT INTO trilhas (id, nome, descricao, nivel, carga_horaria, foco_principal) VALUES
  (1, 'IA para Impacto Social', 'Aplique IA generativa em problemas ligados aos ODS 4, 8, 9 e 10.', 'INTERMEDIARIO', 40, 'IA Responsavel'),
  (2, 'Lideranca Humanizada 2030', 'Desenvolva liderancas empaticas para ambientes hibridos.', 'AVANCADO', 36, 'Soft Skills Futuras'),
  (3, 'Dados para Economia Verde', 'Domine analytics para transicao energetica justa.', 'INICIANTE', 28, 'Dados Sustentaveis');

INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES
  (1, 1),
  (1, 2),
  (1, 4),
  (2, 3),
  (2, 4),
  (3, 2),
  (3, 4);

INSERT INTO usuarios (id, nome, email, area_atuacao, nivel_carreira, data_cadastro) VALUES
  (1, 'Ana Souza', 'ana.souza@example.com', 'Educacao', 'INTERMEDIARIO', '2025-01-15'),
  (2, 'Bruno Lima', 'bruno.lima@example.com', 'Tecnologia', 'AVANCADO', '2025-02-10'),
  (3, 'Carla Mendes', 'carla.mendes@example.com', 'Sustentabilidade', 'INICIANTE', '2025-03-05');

INSERT INTO matriculas (id, usuario_id, trilha_id, data_inscricao, status) VALUES
  (1, 1, 1, '2025-03-10', 'EM_ANDAMENTO'),
  (2, 2, 2, '2025-03-20', 'CONCLUIDA'),
  (3, 3, 3, '2025-04-01', 'INSCRITA');
