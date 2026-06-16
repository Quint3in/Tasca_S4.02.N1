use fruitdb;

CREATE TABLE IF NOT EXISTS `provider` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL UNIQUE,
  `country` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `Fruit` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `weight_in_kilos` int NOT NULL,
  `provider_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_fruit_provider` (`provider_id`),
  CONSTRAINT `fk_fruit_provider` FOREIGN KEY (`provider_id`) REFERENCES `provider` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert sample data
INSERT INTO `provider` (`name`, `country`) VALUES 
  ('Fresh Produce Co', 'Spain'),
  ('Tropical Fruits Ltd', 'Costa Rica'),
  ('Mediterranean Growers', 'Italy');

INSERT INTO `Fruit` (`name`, `weightInKilos`, `provider_id`) VALUES 
  ('Apple', 2, 1),
  ('Orange', 1, 3),
  ('Banana', 3, 2);