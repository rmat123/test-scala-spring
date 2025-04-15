--uruchom raz przy starcie apki w edytorze baz: jdbc:h2:~/test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
-- CREATE TABLE users (id bigint auto_increment not null, username varchar_ignorecase(50) not null, password varchar_ignorecase(50) not null, enabled boolean DEFAULT TRUE, constraint u_username_users unique(username));
-- CREATE TABLE authorities (id bigint auto_increment not null, username varchar_ignorecase(50) not null, authority varchar_ignorecase(50) not null, constraint fk_authorities_users foreign key(username) references users(username));

 INSERT INTO users (id, username, password, enabled) VALUES (1, 'root', '$2a$12$FalV6AlqO0bo/DwHRNImvuikAvJud5Z17eYp6ShGEi6z4UBPnO4ae', true), (2, 'user', '$2a$12$S4HyuY9tKzzf9wvkOqBAMuhQskNvmAPCdw3SvTpiEJmqoMOPaB/J.', true), (3, 'admin', '$2a$12$gzT/XNIIhOkCvTpBAmS3CeHYHu5Q7gMOIJd2qns1TYM/QZkhVh086', true);
 INSERT INTO authorities (id, username, authority) VALUES (1, 'root', 'ROLE_user'), (2, 'root', 'ROLE_admin'), (3, 'user', 'ROLE_user'), (4, 'admin', 'admin');
