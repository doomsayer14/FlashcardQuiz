INSERT INTO DECK (id, name) VALUES (1, 'Java Basics');
INSERT INTO DECK (id, name) VALUES (2, 'Spring Framework');
INSERT INTO DECK (id, name) VALUES (3, 'Database Fundamentals');

INSERT INTO CARD (id, question, answer, deck_id) VALUES (1, 'Що таке JVM?', 'Віртуальна машина Java, яка виконує байткод.', 1);
INSERT INTO CARD (id, question, answer, deck_id) VALUES (2, 'Чим відрізняється JDK від JRE?', 'JDK містить JRE та інструменти розробки; JRE використовується лише для запуску.', 1);
INSERT INTO CARD (id, question, answer, deck_id) VALUES (3, 'Що таке клас у Java?', 'Шаблон (модель) для створення об’єктів.', 1);

INSERT INTO CARD (id, question, answer, deck_id) VALUES (4, 'Що робить @Autowired?', 'Автоматично впроваджує залежність.', 2);
INSERT INTO CARD (id, question, answer, deck_id) VALUES (5, 'Чим відрізняється @Component від @Service?', '@Service використовується для сервісного шару, але функціонально рівні з @Component.', 2);
INSERT INTO CARD (id, question, answer, deck_id) VALUES (6, 'Що таке ApplicationContext?', 'Контейнер Spring, який керує біном.', 2);

INSERT INTO CARD (id, question, answer, deck_id) VALUES (7, 'Що таке первинний ключ?', 'Унікальний ідентифікатор рядка у таблиці.', 3);
INSERT INTO CARD (id, question, answer, deck_id) VALUES (8, 'Що таке зовнішній ключ?', 'Поле, що посилається на первинний ключ іншої таблиці.', 3);
INSERT INTO CARD (id, question, answer, deck_id) VALUES (9, 'Яка різниця між SQL та NoSQL?', 'SQL — реляційні бази даних, NoSQL — документ-орієнтовані, графові та інші.', 3);
