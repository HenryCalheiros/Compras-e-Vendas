CREATE DATABASE Sistema;
USE Sistema;

CREATE TABLE Endereco(
    end_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    end_numero VARCHAR(20),
    end_rua VARCHAR(45),
    end_cidade VARCHAR(45),
    end_estado VARCHAR(45)
);
Insert into Endereco(end_numero, end_rua, end_cidade, end_estado) 
values("232","rua 2", "Cajamar", "Sao paulo");


CREATE TABLE Categoria(
    cat_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    cat_nome VARCHAR(45)
);

CREATE TABLE Produto(
    pro_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    pro_nome VARCHAR(30),
    pro_preco FLOAT,
    pro_qnt INT NOT NULL,
    pro_descricao VARCHAR(500),
    cat_codigo INT NOT NULL,
    FOREIGN KEY(cat_codigo) REFERENCES Categoria(cat_codigo)
);

CREATE TABLE FormaPagamento(
    fpg_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    fpg_nome VARCHAR(45)
);

INSERT INTO FormaPagamento(fpg_nome) VALUES 
('Dinheiro'),
('Cartão de Crédito'),
('Cartão de Débito'),
('PIX'),
('Boleto Bancário'),
('Transferência Bancária'),
('Cheque'),
('Carteira Digital'),
('Crédito na Loja'),
('Vale Presente');
CREATE TABLE Cliente(
    cli_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    cli_cpf VARCHAR(45),
    cli_nome VARCHAR(45),
    cli_email VARCHAR(60),
    cli_telefone VARCHAR(20),
    end_codigo INT NOT NULL,
    FOREIGN KEY(end_codigo) REFERENCES Endereco(end_codigo)
);

CREATE TABLE Fornecedor(
    for_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    for_cnpj VARCHAR(14),
    for_nome VARCHAR(45),
    for_nomefantasia VARCHAR(45),
    for_email VARCHAR(60),
    for_telefone VARCHAR(20),
    end_codigo INT NOT NULL,
    FOREIGN KEY(end_codigo) REFERENCES Endereco(end_codigo)
);
drop table Venda;
CREATE TABLE Venda(
    ven_codigo INT AUTO_INCREMENT NOT NULL PRIMARY KEY,
    ven_precodigo boolean,
    ven_data DATE,
    ven_valorTotal FLOAT,
    cli_codigo INt,
    fpg_codigo INT,
    FOREIGN KEY(cli_codigo) REFERENCES Cliente(cli_codigo),
    FOREIGN KEY(fpg_codigo) REFERENCES FormaPagamento(fpg_codigo)
);

drop table ItemVenda;
CREATE TABLE ItemVenda (
    itv_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    ven_codigo INT,
    pro_codigo INT,
    itv_qnt INT,
    itv_precoTotal FLOAT,
    FOREIGN KEY (ven_codigo) REFERENCES Venda(ven_codigo),
    FOREIGN KEY (pro_codigo) REFERENCES Produto(pro_codigo)
);
drop table Compra;
CREATE TABLE Compra(
    com_codigo INT AUTO_INCREMENT NOT NULL PRIMARY KEY,
    com_precodigo int,
    com_data DATE,
    com_valorTotal FLOAT,
    for_codigo INT,
    fpg_codigo INT,
    FOREIGN KEY(for_codigo) REFERENCES Fornecedor(for_codigo),
    FOREIGN KEY(fpg_codigo) REFERENCES FormaPagamento(fpg_codigo)
);
drop table ItemCompra;
CREATE TABLE ItemCompra (
    itc_codigo INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    com_codigo INT,
    pro_codigo INT,
    itc_qnt INT,
    itc_precoTotal FLOAT,
    FOREIGN KEY (com_codigo) REFERENCES Compra(com_codigo),
    FOREIGN KEY (pro_codigo) REFERENCES Produto(pro_codigo)
);
INSERT INTO Categoria(cat_nome)
VALUES
  ('Eletrônicos'),
  ('Roupas'),
  ('Alimentos'),
  ('Brinquedos'),
  ('Livros'),
  ('Móveis'),
  ('Cosméticos'),
  ('Ferramentas'),
  ('Esportes'),
  ('Papelaria');

select * from cliente;
select * from compra;
select * from fornecedor;
select * from produto;
select * from venda;
select * from Itemvenda;

Update Venda set ven_data = "agua",
cli_codigo = 1, fpg_codigo = 1,
ven_precoTotal = (select pro_preco*itv_qnt from Produto inner join 
ItemVenda using(pro_codigo) where itv_codigo = 1 ) where ven_codigo = 2;


select cli_nome, ven_codigo, itv_codigo from cliente 
inner join Venda using(cli_codigo)
inner join Itemvenda using(ven_codigo);

update Venda set ven_precodigo = true and ven_valorTotal = 1231 where ven_codigo = 10;
