-- 1. Categorias
INSERT INTO categorias (nome) VALUES ('Hortifruti');
INSERT INTO categorias (nome) VALUES ('Padaria');
INSERT INTO categorias (nome) VALUES ('Açougue');
INSERT INTO categorias (nome) VALUES ('Bebidas');
INSERT INTO categorias (nome) VALUES ('Limpeza');

-- 2. Produtos (Agora com Descrição!)
INSERT INTO produtos (nome, descricao, codigo_barras, preco, quantidade_estoque, estoque_minimo, categoria_id) VALUES
('Maçã Fuji (Kg)', 'Maçãs frescas, crocantes e doces, selecionadas diretamente do produtor.', '7890001', 8.99, 100, 10, 1),
('Banana Prata (Kg)', 'Bananas ricas em potássio, ideais para o café da manhã ou lanches.', '7890002', 5.49, 150, 20, 1),
('Pão Francês (Kg)', 'Pãozinho quente e crocante, assado a toda hora na nossa padaria.', '7890003', 12.90, 50, 5, 2),
('Leite Integral 1L', 'Leite puro e rico em cálcio, essencial para a saúde dos ossos.', '7890004', 4.89, 200, 20, 2),
('Picanha Bovina (Kg)', 'Corte nobre, macio e suculento. Perfeito para o seu churrasco de domingo.', '7890005', 69.90, 30, 5, 3),
('Frango Inteiro (Kg)', 'Frango resfriado de alta qualidade, ideal para assados em família.', '7890006', 14.90, 60, 10, 3),
('Coca-Cola 2L', 'O refrigerante mais famoso do mundo. Refrescância garantida.', '7890007', 9.99, 120, 24, 4),
('Cerveja Heineken 330ml', 'Cerveja Premium puro malte. Sabor marcante e qualidade internacional.', '7890008', 5.49, 200, 48, 4),
('Sabão em Pó Omo 1kg', 'Remove as manchas mais difíceis e deixa um perfume duradouro.', '7890009', 18.90, 80, 10, 5),
('Detergente Ypê 500ml', 'Alto poder desengordurante com rendimento superior.', '7890010', 2.99, 150, 30, 5);

-- 3. Usuário Admin
INSERT INTO usuarios (nome, email, senha, cpf, telefone, tipo) VALUES 
('Gerente Nova Cruz', 'admin@gmail.com', '123', '000.000.000-00', '(84) 99999-9999', 'VENDEDOR');