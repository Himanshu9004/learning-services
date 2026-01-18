-- Reconcile user_roles schema: remove composite primary key (user_id, role_id) if present,
-- ensure `id` is the primary key and add a unique index on (user_id, role_id).

DELIMITER $$
CREATE PROCEDURE reconcile_user_roles()
BEGIN
  DECLARE pk_cols TEXT;
  DECLARE idx_count INT DEFAULT 0;

  -- find primary key columns for user_roles
  SELECT GROUP_CONCAT(COLUMN_NAME ORDER BY ORDINAL_POSITION) INTO pk_cols
  FROM information_schema.KEY_COLUMN_USAGE
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user_roles' AND CONSTRAINT_NAME = 'PRIMARY';

  -- if primary key is the composite (user_id,role_id), drop it and make `id` the primary key
  IF pk_cols = 'user_id,role_id' THEN
    ALTER TABLE user_roles DROP PRIMARY KEY;
    -- ensure id column exists and set as primary
    ALTER TABLE user_roles ADD PRIMARY KEY (id);
  ELSEIF pk_cols IS NULL THEN
    -- no primary key present: set id as primary if id exists
    ALTER TABLE user_roles ADD PRIMARY KEY (id);
  END IF;

  -- ensure unique index on (user_id, role_id) exists
  SELECT COUNT(1) INTO idx_count FROM information_schema.STATISTICS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'user_roles' AND (INDEX_NAME = 'uq_user_roles_user_role' OR (GROUP_CONCAT(COLUMN_NAME ORDER BY SEQ_IN_INDEX) = 'user_id,role_id'));

  IF idx_count = 0 THEN
    ALTER TABLE user_roles ADD UNIQUE INDEX uq_user_roles_user_role (user_id, role_id);
  END IF;
END$$

CALL reconcile_user_roles()$$
DROP PROCEDURE reconcile_user_roles$$
DELIMITER ;

