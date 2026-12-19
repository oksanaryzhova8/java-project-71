# Вычислитель отличий (Java)
[![Build](https://github.com/oksanaryzhova8/java-project-71/actions/workflows/build.yml/badge.svg)](https://github.com/oksanaryzhova8/java-project-71/actions/workflows/build.yml)

[![hexlet-check](https://github.com/oksanaryzhova8/java-project-71/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/oksanaryzhova8/java-project-71/actions)

Консольная утилита, которая сравнивает два файла JSON или YAML по ключам первого уровня и выводит разницу в трёх форматах. Вы разбираете аргументы командной строки через picocli, читаете оба формата через Jackson и выносите каждый формат вывода в свой класс. Тесты на JUnit вы пишете сами, а сборка в GitHub Actions проверяет стиль и порог покрытия.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://asciinema.org/a/NFIQgLVMu1ymFsqg4ESeOQeXi

## Стек

- Java

## Установка

<!-- Опишите установку: клонирование, зависимости, переменные окружения -->

```bash
git clone https://github.com/oksanaryzhova8/java-project-71.git
cd java-project-71
```

## Использование

Запуск приложения:

```bash
./build/install/app/bin/app src/test/resources/file1.json src/test/resources/file2.json
```

Пример вывода в формате stylish (JSON):

![Пример работы gendiff в формате stylish](images/gendiff-example.png)

Пример вывода в формате stylish (YAML):

![Пример работы gendiff с YAML](images/gendiff-yaml-example.png)

Пример вывода в формате plain:

![Пример работы gendiff в формате plain](images/gendiff-plain-example.png)

Пример вывода в формате json:

![Пример работы gendiff в формате json](images/gendiff-json-example.png)

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
