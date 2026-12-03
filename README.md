# Лабораторная работа №4 — вариант 14

Проект аренды недвижимости из ЛР №3 хранится в Git. Jenkins сам забирает код и запускает Pipeline после `git push`.

## Где что лежит

| Что | Где |
|---|---|
| Рабочая копия | `D:\Documents\4 курс\7 сем\ИППРПО\LR4` |
| Удаленный репозиторий `origin` | `C:\Users\user\git\rental-service.git` |
| Jenkins | [http://localhost:8080](http://localhost:8080), задание `Lab3-RentalService` |

Каталог `target/` записан в `.gitignore` и в репозиторий не попадает.

## Как запустить Jenkins

Если страница не открывается, дважды щёлкните `start-jenkins.bat` и дождитесь строки `Jenkins is fully up and running`. Окно не закрывайте.

## Что показать

Задание настроено как **Pipeline script from SCM**: Git, ветка `*/main`, файл `Jenkinsfile`. Включен **Poll SCM** с расписанием `* * * * *` — проверка репозитория каждую минуту.

Сборки:

- `#15` — первый запуск из Git, `Finished: SUCCESS`;
- `#16` — автоматический запуск после commit `Add rental duration in days`, 5 тестов, `SUCCESS`;
- `#17` — автоматический запуск commit `Test failure`: Test упал, Package и Finish пропущены;
- `#18` — автоматический запуск commit `Fix test`, снова `SUCCESS`.

После `#16` кнопка **Build Now** не нажималась.
Изменение файла1
изменение2