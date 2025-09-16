# Test Case 3

## Problem
How to get user data with address and cluster name?

## Answer
```sql
--provide table and data
CREATE TABLE user (
  cid INT,
  nama TEXT,
  domisili TEXT,
  umur INT,
  cluster_id INT
);

INSERT INTO user VALUES (10001, 'andi', 'Jakarta', 23, 2);
INSERT INTO user VALUES (10002, 'budi', 'Bandung', 32, 4);
INSERT INTO user VALUES (10003, 'bejo', 'Jakarta', 22, 2);
INSERT INTO user VALUES (10004, 'ijib', 'Bogor', 25, 1);
INSERT INTO user VALUES (10005, 'lala', 'Depok', 28, 5);
sql
Copy code
CREATE TABLE alamat (
  cid INT,
  alamat TEXT
);

INSERT INTO alamat VALUES (10001, 'Jln. Buntu 11');
INSERT INTO alamat VALUES (10002, 'Jln. Panjang 1');
INSERT INTO alamat VALUES (10003, 'Jln. Kelinci 5');
INSERT INTO alamat VALUES (10004, 'Jln. Kecing gg Kelinci 1');
INSERT INTO alamat VALUES (10005, 'BSD RAYA');
sql
Copy code
CREATE TABLE cluster (
  cid INT,
  alamat TEXT
);

INSERT INTO cluster VALUES (1, 'Cluster Visalia');
INSERT INTO cluster VALUES (2, 'Cluster Bellwood');
INSERT INTO cluster VALUES (3, 'Cluster Coatesville');
INSERT INTO cluster VALUES (4, 'Cluster Inne');
INSERT INTO cluster VALUES (5, 'Cluster Lama');

--sql query to get the needed data
SELECT
    u.cid,
    u.nama,
    u.domisili,
    u.umur,
    a.alamat AS alamat,
    c.alamat AS cluster
FROM user u
LEFT JOIN alamat a
    ON u.cid = a.cid
LEFT JOIN cluster c
    ON u.cluster_id = c.cid;
```
![alt text](image.png)