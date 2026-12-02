DROP TABLE IF EXISTS itens_pedido;
DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS produtos;
DROP TABLE IF EXISTS categorias;
DROP TABLE IF EXISTS clientes;

CREATE TABLE IF NOT EXISTS clientes(
id INTENGER PRIMARYKEY AUTOINGREMENT,
nome TEXT NOT NULL,
email TEXT NOT NULL UNIQUE,
telefone TEXT,
data_cadastro TEXT 
);
 
 CREATE TABLE categorias (
 id INTEGER PRIMARY KEY AUTOINCREMENT,
 nome TEXT NOT NULL UNIQUE,
 descricao TEXT
 );
 
 CREATE TABLE produtos (
 id INTEGER PRIMARY KEY AUTOINCREMENT,
 nome TEXT NOT NULL ,
 descricao TEXT ,
 preco REAL NOT NULL,
 estoque INTEGER NOT NULL DEFAULT 0,
 categoria_id INTEGER NOT NULL,
 
 FOREIGN KEY (categoria_id)
 REFERENCES categorias (id)
 );
 
 CREATE TABLE pedidos(
 id INTEGER PRIMARY KEY AUTOINCREMENT,
 cliente_id INTEGER NOT NULL,
 data_pedido TEXT NOT NULL,
 status TEXT NOT NULL,
 
 FOREIGN KEY (cliente_id)
 REFERENCES cliente(id)
 );
 
 CREATE TABLE itens_pedido(
 id INTEGER PRIMARY KEY AUTOINCREMENT,
 pedido_id INTEGER NOT NULL,
 produto_id INTEGER NOT NULL,
 quantidade INTEGER NOT NULL,
 preco_unitario REAL NOT NULL,
 
 FOREIGN KEY (pedido_id)
 REFERENCES produtos (id)
 
 FOREIGN KEY (produto_id)
 REFERENCES produto(id)
 );

 INSERT INTO categorias (nome, descricao)
 VALUES('NoteBook Lenovo', 'Computadores portateis');
 
 INSERT INTO produtos (nome, descricao, preco, estoque, categoria_id)
 VALUES(
 'Notebook Lenovo', 'Computador para trabalho', 3500, 8,1);
 
 INSERT INTO clientes(
 nome, email, telefone, data_cadastro)
 VALUES
 ('Paulo', 'gedeaomajestade@gmail.com', '11961396680', '2026-04-15');
 
 SELECT * FROM itens_pedido;
 SELECT * FROM pedidos;
 SELECT * FROM produtos;
 SELECT * FROM categorias;
 SELECT * FROM clientes;
 
 
 
 
