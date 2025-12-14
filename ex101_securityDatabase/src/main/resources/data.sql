INSERT INTO sec_user (email, encryptedPassword, enabled)
VALUES ('navro@sheridancollege.ca',
'$2a$12$u7veKWaWlk2SPMiW5VRvz.T60fhvE4qHAaEjGJqJanOwq.aqYJ5pG', 1);
-- secure
INSERT INTO sec_user (email, encryptedPassword, enabled)
VALUES ('guest@guest.com', '$2a$10$.H9pub9MuSlF3M/qKXxtgeHFiuKKn288.pKyu/ihe46EEf9pH31Ke', 1);
-- password
INSERT INTO sec_role (roleName)
VALUES ('ROLE_USER');
INSERT INTO sec_role (roleName)
VALUES ('ROLE_GUEST');
INSERT INTO user_role (userId, roleId)
VALUES (1, 1);
INSERT INTO user_role (userId, roleId)
VALUES (2, 2);
