
```bash
mkdir -p bin
javac -d bin src/*.java
```

Para ejecutarlo hacer lo siguiente:

```bash
java -cp bin App <NF1> <NC1> <NF2> <NC2> <TP> <archivo_salida>
```

Ejemplo:

```bash
java -cp bin App 4 6 6 8 64 salida.txt
```


