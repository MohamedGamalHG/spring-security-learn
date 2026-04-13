create table if not exists 'spring'.'users' (
    'id' int not null auto_increment,
    'username' varchar(50) not null,
    'password' varchar(50) not null,
    'enabled' int not null,
    primary key ('id')
);
CREATE TABLE IF NOT EXISTS 'spring'.'authorities' (
    'id' INT NOT NULL AUTO_INCREMENT,
    'username' VARCHAR(45) NOT NULL,
    'authority' VARCHAR(45) NOT NULL,
    PRIMARY KEY ('id'));
