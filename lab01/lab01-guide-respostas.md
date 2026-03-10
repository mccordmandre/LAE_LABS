# Lab 01 — Respostas

## Part 1 Step 1

**Q1.** How many `.class` files are generated? Why?

3 — `X.class`, `Y.class`, `Z.class`. Um `.class` por cada tipo declarado.

**Q2.** How many `.class` files are generated? Why?

1 — `App.class`. Só há um tipo em `App.java`.

**Q3.** Do you observe any errors?

Não. `App.java` não referencia `Y`.

**Q4.** Do you observe any errors?

Sim. `bar()` usa `new Z()` e o `javac` resolve todos os tipos em compile-time, mesmo que `bar()` nunca seja chamado.

**Q5.** Do you observe any errors? Why?

Não. A JVM usa lazy loading — só carrega classes quando são precisas. `Y` e `Z` nunca são usadas em runtime.

**Q6.** At what moment do you observe an error?

Só depois de ENTER. A JVM tenta carregar `X` ao executar `new X().print()` e dá `NoClassDefFoundError`. Lazy loading.

**Q7.** Explain the observed output.

Imprime "I am X version 2". `App.class` refere `X` pelo nome; em runtime a JVM carrega o novo `X.class` sem precisar recompilar `App`.

## Part 1 Step 2

**Q1.** Do you observe any errors?

Sim, `unresolved reference 'X'`. O `kotlinc` não inclui `.` no classpath por defeito.

**Q2.** What `.class` file does Kotlin generate?

`AppKt.class`. Funções top-level estao contidas numa classe `<ficheiro>Kt`.

**Q3.** Explain the reason of the observed error.

`kotlin AppKt` funciona porque adiciona `kotlin-stdlib` ao classpath automaticamente. `java AppKt` falha porque não inclui a stdlib.

**Q4.** Explain what `kotlin` does automatically.

O launcher `kotlin` junta `kotlin-stdlib.jar` ao classpath. Com `java` temos de fazer isso manualmente via `-cp .:path/kotlin-stdlib.jar`.

## Part 2 Step 1

**Q5.** How many JAR files?

9 JARs (app.jar + kotlin-stdlib + guava + dependências transitivas do guava).

**Q6.** Which JAR contains the entry point?

`app.jar`. Contém `META-INF/MANIFEST.MF`, `org/example/App.class`, `org/example/AppKt.class`.

**Q9.** Observations after removing guava.

3 JARs: `annotations-13.0.jar`, `app.jar`, `kotlin-stdlib-2.1.20.jar`. Os 6 JARs do guava desapareceram.

## Part 2 Step 2

**Q11.** How many JARs? Which belong to app/demo?

4 JARs. `app.jar` = módulo app, `demo.jar` = módulo demo, mais `annotations` e `kotlin-stdlib`.

**Q12.** What output? How did Gradle package both modules?

Output: `Hello from demo module, World!`. O Gradle incluiu `demo.jar` na pasta `lib` por causa de `implementation(project(":demo"))`. O script `./app` mete tudo no classpath.

**Q13.** Compare contents of app.jar and demo.jar.

`app.jar` contém `AppKt.class` (Kotlin main). `demo.jar` contém `Greeter.class` (Java). Cada módulo tem o seu JAR; app depende de demo em runtime via classpath.
