INSERT INTO `train_station`(nom, price) VALUES ("Gare SPDC", 200);
INSERT INTO `train_station`(nom, price) VALUES ("Gare Tours", 200);
INSERT INTO `train_station`(nom, price) VALUES ("Gare Routiere", 200);
INSERT INTO `train_station`(nom, price) VALUES ("Gare wsh", 200);



INSERT INTO `street` (`name`, `price`, `house_price`, `nb_house`, `nb_hotel`, `color`) 
VALUES 
('Georges-Courteline',300, 50, 0, 0, "marron"),
('Grand-Marche', 320, 50, 0, 0, 'marron'),
('Blanqui', 330, 50, 0, 0, 'bleu clair'),
('Nationale', 400, 50, 0, 0, 'bleu clair'),
('de la Scellerie', 360, 50, 0, 0, 'bleu clair'),
('des Halles', 370, 100, 0, 0, 'rose'),
('de Bordeaux', 340, 100, 0, 0, 'rose'),
('Ambroise Croizat', 250, 100, 0, 0, 'rose'),
('Anatole France', 230, 100, 0, 0, 'rose'),
('Andre Anguille', 220, 100, 0, 0, 'orange'),
('Andre Cottard', 240, 100, 0, 0, 'orange'),
('Andre Foussier', 210, 100, 0, 0, 'orange'),
('Andre Marteau', 270, 100, 0, 0, 'orange'),
('Andre Theuriet', 260, 100, 0, 0, 'orange'),
('Jeanne d Arc', 200, 150, 0, 0, 'rouge'),
('Victor Hugo', 190, 150, 0, 0, 'rouge'),
('Dames Blanches', 210, 150, 0, 0, 'rouge'),
('General de Gaulle', 220, 150, 0, 0, 'rouge'),
('Pasteur', 230, 150, 0, 0, 'rouge'),
('des Ecoles', 240, 150, 0, 0, 'rouge'),
('de la Loire', 250, 150, 0, 0, 'jaune'),
('des Acacias', 260, 150, 0, 0, 'jaune'),
('des Lilas', 270, 150, 0, 0, 'jaune'),
('des Roses', 280, 150, 0, 0, 'jaune'),
('chez papa', 200, 200, 0, 0, 'vert'),
('chez maman', 190, 200, 0, 0, 'vert'),
('la none', 210, 200, 0, 0, 'vert'),
('dbz', 220, 200, 0, 0, 'vert'),
('OP', 230, 200, 0, 0, 'vert'),
('azi', 200, 200, 0, 0, 'vert'),
('chehhh', 190, 200, 0, 0, 'vert'),
('partout', 210, 200, 0, 0, 'vert'),
('fairy', 220, 200, 0, 0, 'bleu foncé'),
('ok', 230, 200, 0, 0, 'bleu foncé'),
('ash', 200, 200, 0, 0, 'bleu foncé'),
('zofia', 190, 200, 0, 0, 'bleu foncé'),
('merlish', 230, 200, 0, 0, 'bleu foncé'),
('castle', 200, 200, 0, 0, 'bleu foncé'),
('intef', 190, 200, 0, 0, 'bleu foncé');


INSERT INTO `loyers`(`price0`, `price1`, `price2`, `price3`, `price4`, `price5`) 
VALUES (2, 10, 30, 90, 160, 250),
(4, 20, 60, 180, 320, 450),
(8, 40, 100, 300, 450, 600),
(10, 50, 150, 450, 600, 750),
(9, 45, 130, 390, 550, 700),
(12, 60, 180, 500, 700, 900),
(11, 55, 160, 480, 670, 880),
(8, 40, 120, 360, 500, 650),
(7, 35, 100, 300, 420, 550),
(6, 30, 90, 270, 400, 550),
(7, 35, 105, 315, 450, 600),
(6, 30, 90, 270, 400, 550),
(8, 40, 120, 360, 510, 680),
(9, 45, 130, 390, 550, 750),
(5, 25, 75, 225, 350, 500),
(5, 25, 75, 225, 350, 500),
(6, 30, 90, 270, 420, 600),
(6, 30, 90, 270, 420, 600),
(7, 35, 100, 300, 460, 640),
(7, 35, 105, 315, 450, 600),
(8, 40, 120, 360, 500, 700),
(9, 45, 130, 390, 550, 750),
(9, 45, 135, 400, 570, 780),
(10, 50, 150, 450, 640, 850),
(6, 30, 90, 270, 400, 550),
(6, 30, 90, 270, 400, 550),
(7, 35, 100, 300, 420, 550),
(8, 40, 120, 360, 510, 680),
(9, 45, 130, 390, 550, 750),
(6, 30, 90, 270, 400, 550),
(6, 30, 90, 270, 400, 550),
(7, 35, 100, 300, 420, 550),
(10, 50, 150, 450, 640, 850),
(10, 50, 150, 450, 640, 850),
(8, 40, 120, 360, 510, 680),
(7, 35, 105, 315, 450, 600),
(10, 50, 150, 450, 640, 850),
(8, 40, 120, 360, 510, 680),
(7, 35, 105, 315, 450, 600),
(10, 50, 150, 450, 640, 850),
(8, 40, 120, 360, 510, 680),
(7, 35, 105, 315, 450, 600)


            // Jaune
            new Street("de la Loire", 250, new int[] {8, 40, 120, 360, 500, 700}
            new Street("des Acacias", 260, new int[] {9, 45, 130, 390, 550, 750}
            new Street("des Lilas", 270, new int[] {9, 45, 135, 400, 570, 780}
            new Street("des Roses", 280, new int[] {10, 50, 150, 450, 640, 850}

            // Vert
            new Street("chez papa", 200, new int[] {6, 30, 90, 270, 400, 550}
            new Street("chez maman", 190, new int[] {6, 30, 90, 270, 400, 550}
            new Street("la none", 210, new int[] {7, 35, 100, 300, 420, 550}
            new Street("dbz", 220, new int[] {8, 40, 120, 360, 510, 680}
            new Street("OP", 230, new int[] {9, 45, 130, 390, 550, 750}
            
            new Street("azi", 200, new int[] {6, 30, 90, 270, 400, 550}
            new Street("chehhh", 190, new int[] {6, 30, 90, 270, 400, 550}
            new Street("partout", 210, new int[] {7, 35, 100, 300, 420, 550}

            // Bleu foncé
            new Street("fairy", 220, new int[] {10, 50, 150, 450, 640, 850}
            new Street("ok", 230, new int[] {10, 50, 150, 450, 640, 850}
            new Street("ash", 200, new int[] {8, 40, 120, 360, 510, 680}
            new Street("zofia", 190, new int[] {7, 35, 105, 315, 450, 600}
            new Street("merlish", 230, new int[] {10, 50, 150, 450, 640, 850}
            new Street("castle", 200, new int[] {8, 40, 120, 360, 510, 680}
            new Street("intef", 190, new int[] {7, 35, 105, 315, 450, 600}
            new Street("merlish", 230, new int[] {10, 50, 150, 450, 640, 850}
            new Street("castle", 200, new int[] {8, 40, 120, 360, 510, 680}
            new Street("intef", 190, new int[] {7, 35, 105, 315, 450, 600}

#------------------------------------------------------------
#        Script MySQL.
#------------------------------------------------------------


#------------------------------------------------------------
# Table: Loyers
#------------------------------------------------------------

CREATE TABLE Loyers(
        id_loyer Int  Auto_increment  NOT NULL ,
        price0   Int NOT NULL ,
        price1   Int NOT NULL ,
        price2   Int NOT NULL ,
        price3   Int NOT NULL ,
        price4   Int NOT NULL ,
        price5   Int NOT NULL
	,CONSTRAINT Loyers_PK PRIMARY KEY (id_loyer)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Bank
#------------------------------------------------------------

CREATE TABLE Bank(
        id_b  Int  Auto_increment  NOT NULL ,
        solde Int NOT NULL
	,CONSTRAINT Bank_PK PRIMARY KEY (id_b)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Player
#------------------------------------------------------------

CREATE TABLE Player(
        id_p  Int NOT NULL ,
        name  Varchar (40) NOT NULL ,
        pos_j Int NOT NULL ,
        nb_ts Int NOT NULL ,
        image Varchar (40) ,
        id_b  Int
	,CONSTRAINT Player_PK PRIMARY KEY (id_p)

	,CONSTRAINT Player_Bank_FK FOREIGN KEY (id_b) REFERENCES Bank(id_b)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Street
#------------------------------------------------------------

CREATE TABLE Street(
        id_street   Int  Auto_increment  NOT NULL ,
        name        Varchar (70) NOT NULL ,
        price       Int NOT NULL ,
        house_price Int NOT NULL ,
        nb_house    Int NOT NULL ,
        nb_hotel    Int NOT NULL ,
        color       Varchar (40) NOT NULL ,
        id_loyer    Int,
        id_p        Int
	,CONSTRAINT Street_PK PRIMARY KEY (id_street)

	,CONSTRAINT Street_Loyers_FK FOREIGN KEY (id_loyer) REFERENCES Loyers(id_loyer)
	,CONSTRAINT Street_Player0_FK FOREIGN KEY (id_p) REFERENCES Player(id_p)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Gameboard
#------------------------------------------------------------

CREATE TABLE Gameboard(
        id_gb Int  Auto_increment  NOT NULL ,
        size  Int NOT NULL
	,CONSTRAINT Gameboard_PK PRIMARY KEY (id_gb)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Game
#------------------------------------------------------------

CREATE TABLE Game(
        id_g  Int  Auto_increment  NOT NULL ,
        id_gb Int NOT NULL
	,CONSTRAINT Game_PK PRIMARY KEY (id_g)

	,CONSTRAINT Game_Gameboard_FK FOREIGN KEY (id_gb) REFERENCES Gameboard(id_gb)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Train_station
#------------------------------------------------------------

CREATE TABLE Train_station(
        id_ts Int  Auto_increment  NOT NULL ,
        nom   Varchar (40) NOT NULL ,
        price Int NOT NULL ,
        id_p  Int
	,CONSTRAINT Train_station_PK PRIMARY KEY (id_ts)

	,CONSTRAINT Train_station_Player_FK FOREIGN KEY (id_p) REFERENCES Player(id_p)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: Gb_streets
#------------------------------------------------------------

CREATE TABLE Gb_streets(
        id_gb     Int NOT NULL ,
        id_street Int NOT NULL
	,CONSTRAINT Gb_streets_PK PRIMARY KEY (id_gb,id_street)

	,CONSTRAINT Gb_streets_Gameboard_FK FOREIGN KEY (id_gb) REFERENCES Gameboard(id_gb)
	,CONSTRAINT Gb_streets_Street0_FK FOREIGN KEY (id_street) REFERENCES Street(id_street)
)ENGINE=InnoDB;


#------------------------------------------------------------
# Table: players_game
#------------------------------------------------------------

CREATE TABLE players_game(
        id_g Int NOT NULL ,
        id_p Int NOT NULL
	,CONSTRAINT players_game_PK PRIMARY KEY (id_g,id_p)

	,CONSTRAINT players_game_Game_FK FOREIGN KEY (id_g) REFERENCES Game(id_g)
	,CONSTRAINT players_game_Player0_FK FOREIGN KEY (id_p) REFERENCES Player(id_p)
)ENGINE=InnoDB;