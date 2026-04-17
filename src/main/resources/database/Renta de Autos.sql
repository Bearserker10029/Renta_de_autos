-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema Renta de Autos
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema Renta de Autos
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `Renta de Autos` DEFAULT CHARACTER SET utf8 ;
USE `Renta de Autos` ;

-- -----------------------------------------------------
-- Table `Renta de Autos`.`seguro`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Renta de Autos`.`seguro` (
  `idseguro` INT NOT NULL auto_increment,
  `empresa_aseguradora` VARCHAR(45) NULL,
  `cobertura_maxima` DOUBLE NULL,
  `tarifa` DOUBLE NULL,
  PRIMARY KEY (`idseguro`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Renta de Autos`.`sede`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Renta de Autos`.`sede` (
  `idsede` INT NOT NULL auto_increment,
  `distrito` VARCHAR(45) NOT NULL,
  `direccion` VARCHAR(200) NOT NULL,
  PRIMARY KEY (`idsede`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Renta de Autos`.`auto`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Renta de Autos`.`auto` (
  `idauto` INT NOT NULL auto_increment,
  `modelo` VARCHAR(45) NOT NULL,
  `color` VARCHAR(45) NOT NULL,
  `kilometraje` INT NULL,
  `costo_por_dia` DOUBLE NULL,
  `sede_idsede` INT NOT NULL,
  PRIMARY KEY (`idauto`),
  INDEX `fk_auto_sede1_idx` (`sede_idsede` ASC) VISIBLE,
  CONSTRAINT `fk_auto_sede1`
    FOREIGN KEY (`sede_idsede`)
    REFERENCES `Renta de Autos`.`sede` (`idsede`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Renta de Autos`.`usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Renta de Autos`.`usuario` (
  `idusuario` INT NOT NULL,
  `nombres` VARCHAR(45) NOT NULL,
  `apellidos` VARCHAR(45) NOT NULL,
  `telefono` INT NOT NULL,
  PRIMARY KEY (`idusuario`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Renta de Autos`.`renta_auto`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Renta de Autos`.`renta_auto` (
  `idrenta_auto` INT NOT NULL,
  `seguro_idseguro` INT NOT NULL,
  `cancelada` TINYINT NULL,
  `fecha_inicio` DATE NOT NULL,
  `fecha_fin` DATE NOT NULL,
  `auto_idauto` INT NOT NULL,
  `usuario_idusuario` INT NOT NULL,
  PRIMARY KEY (`idrenta_auto`),
  INDEX `fk_renta_auto_seguro_idx` (`seguro_idseguro` ASC) VISIBLE,
  INDEX `fk_renta_auto_auto1_idx` (`auto_idauto` ASC) VISIBLE,
  INDEX `fk_renta_auto_usuario1_idx` (`usuario_idusuario` ASC) VISIBLE,
  CONSTRAINT `fk_renta_auto_seguro`
    FOREIGN KEY (`seguro_idseguro`)
    REFERENCES `Renta de Autos`.`seguro` (`idseguro`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_renta_auto_auto1`
    FOREIGN KEY (`auto_idauto`)
    REFERENCES `Renta de Autos`.`auto` (`idauto`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_renta_auto_usuario1`
    FOREIGN KEY (`usuario_idusuario`)
    REFERENCES `Renta de Autos`.`usuario` (`idusuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Renta de Autos`.`credenciales_usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Renta de Autos`.`credenciales_usuario` (
  `correo` VARCHAR(45) NOT NULL,
  `contraseña_encriptada` VARCHAR(45) NOT NULL,
  `idusuario` INT NOT NULL,
  PRIMARY KEY (`idusuario`),
  CONSTRAINT `idusuario`
    FOREIGN KEY (`idusuario`)
    REFERENCES `Renta de Autos`.`usuario` (`idusuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
