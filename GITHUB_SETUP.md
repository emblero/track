# Инструкция по загрузке проекта на GitHub

## Шаг 1: Подготовка проекта (уже выполнено)

✅ Git репозиторий инициализирован
✅ Создан .gitignore файл

## Шаг 2: Добавление файлов в Git

Выполните следующие команды в терминале (в папке проекта):

```bash
git add .
git commit -m "Initial commit: Student Performance Tracking System"
```

## Шаг 3: Создание репозитория на GitHub

1. Зайдите на https://github.com и войдите в свой аккаунт
2. Нажмите кнопку "+" в правом верхнем углу
3. Выберите "New repository"
4. Заполните форму:
   - **Repository name**: `student-performance-tracker` (или другое имя)
   - **Description**: "Система учета успеваемости студентов по курсу"
   - **Visibility**: Public или Private (на ваше усмотрение)
   - **НЕ** ставьте галочки на "Initialize this repository with a README"
5. Нажмите "Create repository"

## Шаг 4: Связывание локального репозитория с GitHub

После создания репозитория GitHub покажет вам команды. Выполните:

```bash
git remote add origin https://github.com/ВАШ_USERNAME/student-performance-tracker.git
```

Замените `ВАШ_USERNAME` на ваш GitHub username.

## Шаг 5: Загрузка кода на GitHub

```bash
git branch -M main
git push -u origin main
```

Если GitHub попросит авторизацию:
- Используйте Personal Access Token (не пароль)
- Или используйте GitHub CLI: `gh auth login`

## Готово! 🎉

Ваш проект теперь на GitHub по адресу:
`https://github.com/ВАШ_USERNAME/student-performance-tracker`

---

## Альтернативный способ (через GitHub CLI)

Если у вас установлен GitHub CLI:

```bash
gh repo create student-performance-tracker --public --source=. --remote=origin --push
```

---

## Полезные команды Git

```bash
# Проверить статус
git status

# Посмотреть историю коммитов
git log

# Добавить изменения
git add .
git commit -m "Описание изменений"

# Отправить изменения на GitHub
git push

# Получить изменения с GitHub
git pull
```

