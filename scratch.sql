CREATE TABLE test_unique (
  id INT PRIMARY KEY AUTO_INCREMENT,
  account VARCHAR(50),
  deleted BIGINT NULL,
  UNIQUE KEY uk_acc_del (account, deleted)
);
INSERT INTO test_unique(account, deleted) VALUES ('user1', NULL);
INSERT INTO test_unique(account, deleted) VALUES ('user1', NULL);
SELECT * FROM test_unique;
DROP TABLE test_unique;
