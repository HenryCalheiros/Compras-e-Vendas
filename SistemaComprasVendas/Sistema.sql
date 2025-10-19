DROP DATABASE IF EXISTS Sistema;
CREATE DATABASE Sistema;
USE Sistema;

CREATE TABLE produto(
	pro_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    pro_nome VARCHAR(60),
    pro_desc VARCHAR(200),
    pro_precovenda DECIMAL(8,2),
    pro_qtdestoque INT
);

CREATE TABLE fornecedor(
	for_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    for_nome VARCHAR(80),
    for_nomefantasia VARCHAR(80),
    for_cnpj VARCHAR(18),
    for_email VARCHAR(60),
    for_telefone VARCHAR(15),
    for_numero VARCHAR(60),
    for_bairro VARCHAR(60),
    for_municipio VARCHAR(60),
    for_uf VARCHAR(2)
);

CREATE TABLE TIPOS_Nota(
	tip_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    tip_nome VARCHAR(30)
    
);
INSERT INTO TIPOS_Nota VALUES (NULL, "Compra"), (NULL, "Venda");

select * from TIPOS_Nota;

CREATE TABLE cliente(
	cli_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    cli_nome VARCHAR(60),
    cli_CPF VARCHAR(18),
    cli_email VARCHAR(60),
    cli_telefone VARCHAR(15),
    cli_numero VARCHAR(60),
    cli_bairro VARCHAR(60),
    cli_cidade VARCHAR(60),
    cli_uf VARCHAR(2)
);

CREATE TABLE notas(
	not_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    not_data DATE,
    cli_codigo INT,
    for_codigo INT,
    tip_codigo INT,
    
    FOREIGN KEY (cli_codigo) REFERENCES cliente (cli_codigo),
    FOREIGN KEY (for_codigo) REFERENCES fornecedor (for_codigo),
    FOREIGN KEY (tip_codigo) REFERENCES TIPOS_Nota (tip_codigo)
);

CREATE TABLE itemNota(
	itm_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    itm_quantidade INT,
    pro_codigo INT,
    not_codigo INT,
    
    FOREIGN KEY (pro_codigo) REFERENCES produto (pro_codigo),
    FOREIGN KEY (not_codigo) REFERENCES notas (not_codigo)
    
);

INSERT INTO produto (pro_nome, pro_desc, pro_precovenda, pro_qtdestoque) VALUES
('Pão Francês', 'Pão francês fresquinho', 0.50, 500),
('Pão de Forma', 'Pão de forma integral', 5.00, 100),
('Croissant', 'Croissant amanteigado', 3.50, 80),
('Bolo de Chocolate', 'Bolo de chocolate 500g', 20.00, 40),
('Bolo de Cenoura', 'Bolo de cenoura com cobertura', 18.00, 35),
('Pão de Queijo', 'Pão de queijo quentinho', 1.50, 200),
('Rosca Doce', 'Rosca doce com açúcar', 4.00, 60),
('Biscoito de Polvilho', 'Pacote com 200g', 6.00, 90),
('Café Torrado', 'Pacote de café 500g', 15.00, 70),
('Leite Integral', 'Leite integral 1L', 4.50, 120);

INSERT INTO fornecedor (for_nome, for_nomefantasia, for_cnpj, for_email, for_telefone, for_numero, for_bairro, for_municipio, for_uf) VALUES
('Farinhas São João', 'Farinhas SJ', '12.345.678/0001-90', 'contato@farinhas.com', '11987654321', '100', 'Centro', 'São Paulo', 'SP'),
('Laticínios Brasil', 'Laticínios BR', '98.765.432/0001-12', 'vendas@laticinios.com', '11998765432', '200', 'Jardins', 'São Paulo', 'SP'),
('Cafés do Sul', 'Cafés Sul', '11.222.333/0001-44', 'comercial@cafesul.com', '1133345566', '300', 'Vila Nova', 'Rio de Janeiro', 'RJ'),
('Açúcares Gerais', 'Açúcar e Cia', '22.333.444/0001-55', 'suporte@acucarcia.com', '11911223344', '400', 'Moema', 'São Paulo', 'SP'),
('Ovos Santa Clara', 'Ovos SC', '33.444.555/0001-66', 'contato@ovos.com', '11999887766', '500', 'Santana', 'São Paulo', 'SP'),
('Chocolates Bom Gosto', 'Chocolates BG', '44.555.666/0001-77', 'vendas@chocolatesbg.com', '11887766554', '600', 'Itaim', 'São Paulo', 'SP'),
('Manteigas & Cia', 'Manteigas', '55.666.777/0001-88', 'suporte@manteigas.com', '11988776655', '700', 'Vila Mariana', 'São Paulo', 'SP'),
('Frutas Tropicais', 'Frutas Trop', '66.777.888/0001-99', 'contato@frutastrop.com', '11977665544', '800', 'Pinheiros', 'São Paulo', 'SP'),
('Fermentos Fáceis', 'Fermentos', '77.888.999/0001-00', 'comercial@fermentos.com', '11966554433', '900', 'Liberdade', 'São Paulo', 'SP'),
('Leiteiras Unidas', 'Leiteiras', '88.999.000/0001-11', 'vendas@leiteiras.com', '11955443322', '1000', 'Campo Belo', 'São Paulo', 'SP');

INSERT INTO cliente (cli_nome, cli_CPF, cli_email, cli_telefone, cli_numero, cli_bairro, cli_cidade, cli_uf) VALUES
('Maria Oliveira', '123.456.789-01', 'maria@email.com', '11912340001', '10', 'Centro', 'São Paulo', 'SP'),
('João Silva', '987.654.321-02', 'joao@email.com', '11912340002', '20', 'Jardins', 'São Paulo', 'SP'),
('Ana Souza', '111.222.333-03', 'ana@email.com', '11912340003', '30', 'Moema', 'São Paulo', 'SP'),
('Carlos Lima', '444.555.666-04', 'carlos@email.com', '11912340004', '40', 'Santana', 'São Paulo', 'SP'),
('Fernanda Costa', '777.888.999-05', 'fernanda@email.com', '11912340005', '50', 'Pinheiros', 'São Paulo', 'SP'),
('Ricardo Santos', '000.111.222-06', 'ricardo@email.com', '11912340006', '60', 'Liberdade', 'São Paulo', 'SP'),
('Patrícia Almeida', '333.444.555-07', 'patricia@email.com', '11912340007', '70', 'Vila Mariana', 'São Paulo', 'SP'),
('Eduardo Pereira', '666.777.888-08', 'eduardo@email.com', '11912340008', '80', 'Campo Belo', 'São Paulo', 'SP'),
('Juliana Rodrigues', '999.000.111-09', 'juliana@email.com', '11912340009', '90', 'Jardim América', 'São Paulo', 'SP'),
('Marcelo Fernandes', '222.333.444-10', 'marcelo@email.com', '11912340010', '100', 'Vila Nova', 'São Paulo', 'SP');




