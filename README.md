Os dois endpoints criados podem ser testados pelo swagger usando localhost

http://localhost:8080/swagger-ui/index.html#/

O layer de cache foi feito em redis. Para que ele funcione pode rodar o redis usando docker com esse comando no windows:

docker run -d --name redis -p 6379:6379 redis
