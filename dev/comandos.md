# Comandos

## Conexão via linha de comando
```bash
docker exec -it javify-mongodb mongosh -u admin -p admin
```

## Mongo
- Exibir bando de dados
```sh
show dbs
```

- Criar bando de dados ou usar um banco de dados
```sh
use javify_db
```

- Exibir collections
```sh
show collections 
```

- Inserir um registro
```shell
db.albuns.insertOne({
  "titulo": "Teste",
  "ano_lancamento": 1990,
  "genero": "Teste",
  "capa_url": "http://localhost:8080/capa/552",
  "artistas": [
    {"nome": "Artista Teste", "funcao": "Artista Principal"}
  ],
  "faixas": [
    {"numero": 1, "titulo": "musica 1", "duracao_segundos": 102},
    {"numero": 2, "titulo": "musica 2", "duracao_segundos": 102}
  ]
})
```

- Query filtrando por um campo
```shell
db.albuns.find({"ano_lancamento": 1990})
```

- Query filtrando com regex
```shell
db.albuns.find({"titulo":{"$regex": ".*teste.*", "$options":"i"}})
```

- Criação de índex/índice
```shell
db.albuns.createIndex({"titulo":1})
```

- Visualizar índices criados
```shell
db.albuns.getIndexes()
```