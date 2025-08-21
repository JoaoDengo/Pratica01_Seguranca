ALTER TABLE tb_user
    ADD COLUMN clearence VARCHAR(50);

UPDATE tb_user
SET clearence = 'USER'
WHERE clearence IS NULL;


ALTER TABLE tb_product
    ADD COLUMN clearence VARCHAR(50) NOT NULL DEFAULT 'CONFIDENTIAL';

UPDATE tb_product
SET clearence = 'CONFIDENTIAL'
WHERE clearence IS NULL;

CREATE TABLE tb_audit_log (
      id SERIAL PRIMARY KEY,
      user_id BIGINT NOT NULL,
      action VARCHAR(50) NOT NULL,
      product_id BIGINT,
      timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
