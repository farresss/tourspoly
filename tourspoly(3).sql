-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : lun. 06 jan. 2025 à 22:37
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `tourspoly`
--

-- --------------------------------------------------------

--
-- Structure de la table `assets`
--

CREATE TABLE `assets` (
  `id_img` int(11) NOT NULL,
  `chemin` varchar(150) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `assets`
--

INSERT INTO `assets` (`id_img`, `chemin`) VALUES
(1, 'assets\\image_centre.png'),
(2, 'assets\\le_hebs.png'),
(3, 'assets\\parc_gratuit.png'),
(4, 'assets\\aller_mathis.png'),
(5, 'assets\\depart.png'),
(6, 'assets\\gare.png'),
(7, 'assets\\chance2.jpg'),
(8, 'assets\\cdm.jpg'),
(9, 'assets\\hotel.png'),
(10, 'assets\\maison.png');

-- --------------------------------------------------------

--
-- Structure de la table `bank`
--

CREATE TABLE `bank` (
  `id` int(11) NOT NULL,
  `solde` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Structure de la table `cartechance`
--

CREATE TABLE `cartechance` (
  `id` int(11) NOT NULL,
  `texte` varchar(150) NOT NULL,
  `valeur` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `cartechance`
--

INSERT INTO `cartechance` (`id`, `texte`, `valeur`) VALUES
(1, 'Visitez la cathédrale Saint-Gatien, recevez 50€', 50),
(2, 'Amende de stationnement au Vieux Tours, payez 20€', -20),
(3, 'Subvention pour la Place Plumereau, recevez 100€', 100),
(4, 'Réparations au château de Tours, payez 150€', -150),
(5, 'Vous gagnez un bonus de 100', 100),
(6, 'Vous trouvez un billet de 200', 200),
(7, 'Un ami vous offre 150', 150),
(8, 'Vous recevez une prime de 300', 300),
(9, 'Loterie : 500 gagnés', 500),
(10, 'Un cadeau inattendu de 250', 250),
(11, 'Remboursement de 400', 400),
(12, 'Frais annulés : 350 économisés', 350),
(13, 'Réduction sur un achat : 200 économisés', 200),
(14, 'Commission de 450 reçue', 450),
(15, 'Dividendes : 100 reçus', 100),
(16, 'Vous vendez un objet pour 300', 300),
(17, 'Vous gagnez une compétition : 500', 500),
(18, 'Retrouvé 200 en espèces', 200),
(19, 'Vous économisez 150 sur des frais', 150),
(20, 'Récompense de fidélité : 250', 250),
(21, 'Bonus de performance : 350', 350),
(22, 'Gain exceptionnel : 400', 400),
(23, 'Un remboursement de 450', 450),
(24, 'Récompense aléatoire : 500', 500),
(25, 'Un bon de 300', 300),
(26, 'Une opportunité vous rapporte 250', 250),
(27, 'Loto : gain de 150', 150),
(28, 'Réduction fiscale : 100', 100),
(29, 'Surprise : gain de 200', 200),
(30, 'Un client satisfait offre 300', 300),
(31, 'Vous gagnez 400 en loterie', 400),
(32, 'Un pari réussi : 350', 350),
(33, 'Un ancien investissement rapporte 450', 450),
(34, 'Un cadeau inattendu de 500', 500);

-- --------------------------------------------------------

--
-- Structure de la table `cartefortune`
--

CREATE TABLE `cartefortune` (
  `id` int(11) NOT NULL,
  `texte` varchar(150) NOT NULL,
  `valeur` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `cartefortune`
--

INSERT INTO `cartefortune` (`id`, `texte`, `valeur`) VALUES
(1, 'Avancez de 2 cases grâce à une prime inattendue.', 2),
(2, 'Reculez de 3 cases, un imprévu vous ralentit.', -3),
(3, 'Avancez de 5 cases, vous avez pris un raccourci.', 5),
(4, 'Reculez de 4 cases, une rue est en travaux.', -4),
(5, 'Avancez de 8 cases, vous trouvez une route rapide.', 8),
(6, 'Reculez de 6 cases, vous êtes bloqué dans un embouteillage.', -6),
(7, 'Avancez de 10 cases, un taxi express vous aide.', 10),
(8, 'Reculez de 1 case, une erreur de parcours.', -1),
(9, 'Avancez de 3 cases, grâce à une bonne décision.', 3),
(10, 'Reculez de 2 cases, une dépense imprévue vous arrête.', -2),
(11, 'Avancez de 12 cases, jackpot de chance !', 12),
(12, 'Reculez de 7 cases, un vol annulé vous freine.', -7),
(13, 'Avancez de 9 cases, vous suivez une bonne intuition.', 9),
(14, 'Reculez de 5 cases, une pénalité vous ralentit.', -5),
(15, 'Avancez de 7 cases, une opportunité en or !', 7),
(16, 'Reculez de 9 cases, mauvais choix d’itinéraire.', -9),
(17, 'Avancez de 4 cases, une promotion surprise !', 4),
(18, 'Reculez de 10 cases, une dette vous rattrape.', -10),
(19, 'Avancez de 6 cases, une bonne nouvelle accélère votre projet.', 6),
(20, 'Reculez de 8 cases, des travaux imprévus.', -8),
(21, 'Avancez de 11 cases, un investissement fructueux.', 11),
(22, 'Reculez de 12 cases, un accident vous retarde.', -12),
(23, 'Avancez de 1 case, un petit bonus inattendu.', 1),
(24, 'Reculez de 11 cases, un contrat annulé.', -11),
(25, 'Avancez de 2 cases, un voisin sympathique vous aide.', 2),
(26, 'Reculez de 4 cases, une dispute de voisinage.', -4),
(27, 'Avancez de 5 cases, une nouvelle opportunité.', 5),
(28, 'Reculez de 3 cases, une erreur administrative.', -3),
(29, 'Avancez de 8 cases, votre investissement porte ses fruits.', 8),
(30, 'Reculez de 6 cases, des taxes imprévues.', -6);

-- --------------------------------------------------------

--
-- Structure de la table `game`
--

CREATE TABLE `game` (
  `id_g` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Structure de la table `loyers`
--

CREATE TABLE `loyers` (
  `id_loyer` int(11) NOT NULL,
  `price0` int(11) NOT NULL,
  `price1` int(11) NOT NULL,
  `price2` int(11) NOT NULL,
  `price3` int(11) NOT NULL,
  `price4` int(11) NOT NULL,
  `price5` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `loyers`
--

INSERT INTO `loyers` (`id_loyer`, `price0`, `price1`, `price2`, `price3`, `price4`, `price5`) VALUES
(0, 2, 10, 30, 90, 160, 250),
(2, 4, 20, 60, 180, 320, 450),
(3, 8, 40, 100, 300, 450, 600),
(4, 10, 50, 150, 450, 600, 750),
(5, 9, 45, 130, 390, 550, 700),
(6, 12, 60, 180, 500, 700, 900),
(7, 11, 55, 160, 480, 670, 880),
(8, 8, 40, 120, 360, 500, 650),
(9, 7, 35, 100, 300, 420, 550),
(10, 6, 30, 90, 270, 400, 550),
(11, 7, 35, 105, 315, 450, 600),
(12, 6, 30, 90, 270, 400, 550),
(13, 8, 40, 120, 360, 510, 680),
(14, 9, 45, 130, 390, 550, 750),
(15, 5, 25, 75, 225, 350, 500),
(16, 5, 25, 75, 225, 350, 500),
(17, 6, 30, 90, 270, 420, 600),
(18, 6, 30, 90, 270, 420, 600),
(19, 7, 35, 100, 300, 460, 640),
(20, 7, 35, 105, 315, 450, 600),
(21, 8, 40, 120, 360, 500, 700),
(22, 9, 45, 130, 390, 550, 750),
(23, 9, 45, 135, 400, 570, 780),
(24, 10, 50, 150, 450, 640, 850),
(25, 6, 30, 90, 270, 400, 550),
(26, 6, 30, 90, 270, 400, 550),
(27, 7, 35, 100, 300, 420, 550),
(28, 8, 40, 120, 360, 510, 680),
(29, 9, 45, 130, 390, 550, 750),
(30, 6, 30, 90, 270, 400, 550),
(31, 6, 30, 90, 270, 400, 550),
(32, 7, 35, 100, 300, 420, 550),
(33, 10, 50, 150, 450, 640, 850),
(34, 10, 50, 150, 450, 640, 850),
(35, 8, 40, 120, 360, 510, 680),
(36, 7, 35, 105, 315, 450, 600),
(37, 10, 50, 150, 450, 640, 850),
(38, 8, 40, 120, 360, 510, 680),
(39, 7, 35, 105, 315, 450, 600),
(40, 10, 50, 150, 450, 640, 850),
(41, 8, 40, 120, 360, 510, 680),
(42, 7, 35, 105, 315, 450, 600);

-- --------------------------------------------------------

--
-- Structure de la table `player`
--

CREATE TABLE `player` (
  `id_p` int(11) NOT NULL,
  `name` varchar(40) NOT NULL,
  `pos_j` int(11) NOT NULL,
  `nb_ts` int(11) NOT NULL,
  `image` varchar(40) DEFAULT NULL,
  `id_bank` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Structure de la table `players_game`
--

CREATE TABLE `players_game` (
  `id_g` int(11) NOT NULL,
  `id_p` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Structure de la table `street`
--

CREATE TABLE `street` (
  `id_street` int(11) NOT NULL,
  `name` varchar(70) NOT NULL,
  `price` int(11) NOT NULL,
  `house_price` int(11) NOT NULL,
  `nb_house` int(11) NOT NULL,
  `nb_hotel` int(11) NOT NULL,
  `color` varchar(40) NOT NULL,
  `id_loyer` int(11) DEFAULT NULL,
  `id_p` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `street`
--

INSERT INTO `street` (`id_street`, `name`, `price`, `house_price`, `nb_house`, `nb_hotel`, `color`, `id_loyer`, `id_p`) VALUES
(1, 'Georges-Courteline', 300, 50, 0, 0, 'marron', 0, NULL),
(2, 'Grand-Marche', 320, 50, 0, 0, 'marron', 2, NULL),
(3, 'Blanqui', 330, 50, 0, 0, 'marron', 3, NULL),
(4, 'Nationale', 400, 50, 0, 0, 'bleu clair', 4, NULL),
(5, 'de la Scellerie', 360, 50, 0, 0, 'bleu clair', 5, NULL),
(6, 'des Halles', 370, 100, 0, 0, 'bleu clair', 6, NULL),
(7, 'de Bordeaux', 340, 100, 0, 0, 'rose', 7, NULL),
(8, 'Ambroise Croizat', 250, 100, 0, 0, 'rose', 8, NULL),
(9, 'Anatole France', 230, 100, 0, 0, 'rose', 9, NULL),
(10, 'Andre Anguille', 220, 100, 0, 0, 'orange', 10, NULL),
(11, 'Andre Cottard', 240, 100, 0, 0, 'orange', 11, NULL),
(12, 'Andre Foussier', 210, 100, 0, 0, 'orange', 12, NULL),
(13, 'Andre Marteau', 270, 100, 0, 0, 'orange', 13, NULL),
(14, 'Andre Theuriet', 260, 100, 0, 0, 'rouge', 14, NULL),
(15, 'Jeanne d Arc', 200, 150, 0, 0, 'rouge', 15, NULL),
(16, 'Victor Hugo', 190, 150, 0, 0, 'rouge', 16, NULL),
(17, 'Dames Blanches', 210, 150, 0, 0, 'jaune', 17, NULL),
(18, 'General de Gaulle', 220, 150, 0, 0, 'jaune', 18, NULL),
(19, 'Pasteur', 230, 150, 0, 0, 'jaune', 19, NULL),
(20, 'des Ecoles', 240, 150, 0, 0, 'jaune', 20, NULL),
(21, 'de la Loire', 250, 150, 0, 0, 'vert', 21, NULL),
(22, 'des Acacias', 260, 150, 0, 0, 'vert', 22, NULL),
(23, 'des Lilas', 270, 150, 0, 0, 'vert', 23, NULL),
(24, 'des Roses', 280, 150, 0, 0, 'bleu fonce', 24, NULL),
(25, 'de la Bourde', 200, 200, 0, 0, 'bleu fonce', 25, NULL),
(26, 'de la Psalette', 190, 200, 0, 0, 'bleu fonce', 26, NULL),
(27, 'de la Moquerie', 210, 200, 0, 0, 'bleu fonce', 27, NULL),
(28, 'de la Catiche', 220, 200, 0, 0, 'vert', 28, NULL),
(29, 'de la Cunette', 230, 200, 0, 0, 'vert', 29, NULL),
(30, 'du Fouarre', 200, 200, 0, 0, 'vert', 30, NULL),
(31, 'de l’Orillon', 190, 200, 0, 0, 'vert', 31, NULL),
(32, 'de la Cassotte', 210, 200, 0, 0, 'vert', 32, NULL),
(33, 'des Salorges', 220, 200, 0, 0, 'bleu fonce', 33, NULL),
(34, 'Riblette', 230, 200, 0, 0, 'bleu fonce', 34, NULL),
(35, 'Léonard de Vinci', 200, 200, 0, 0, 'bleu fonce', 35, NULL),
(36, 'Maupas', 190, 200, 0, 0, 'bleu fonce', 36, NULL),
(37, 'Henri Barbusse', 230, 200, 0, 0, 'bleu fonce', 37, NULL);

-- --------------------------------------------------------

--
-- Structure de la table `train_station`
--

CREATE TABLE `train_station` (
  `id_ts` int(11) NOT NULL,
  `nom` varchar(40) NOT NULL,
  `prix_achat` int(11) NOT NULL,
  `loyer` int(11) NOT NULL,
  `id_p` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `train_station`
--

INSERT INTO `train_station` (`id_ts`, `nom`, `prix_achat`, `loyer`, `id_p`) VALUES
(1, 'Gare SPDC', 200, 25, NULL),
(2, 'Gare Tours', 200, 25, NULL),
(3, 'Gare Routiere', 200, 25, NULL),
(4, 'Gare LVAD', 200, 25, NULL);

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `assets`
--
ALTER TABLE `assets`
  ADD PRIMARY KEY (`id_img`);

--
-- Index pour la table `bank`
--
ALTER TABLE `bank`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `cartechance`
--
ALTER TABLE `cartechance`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `cartefortune`
--
ALTER TABLE `cartefortune`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `game`
--
ALTER TABLE `game`
  ADD PRIMARY KEY (`id_g`);

--
-- Index pour la table `loyers`
--
ALTER TABLE `loyers`
  ADD PRIMARY KEY (`id_loyer`);

--
-- Index pour la table `player`
--
ALTER TABLE `player`
  ADD PRIMARY KEY (`id_p`),
  ADD KEY `Player_Bank_FK` (`id_bank`);

--
-- Index pour la table `players_game`
--
ALTER TABLE `players_game`
  ADD PRIMARY KEY (`id_g`,`id_p`),
  ADD KEY `players_game_Player0_FK` (`id_p`);

--
-- Index pour la table `street`
--
ALTER TABLE `street`
  ADD PRIMARY KEY (`id_street`),
  ADD KEY `Street_Loyers_FK` (`id_loyer`),
  ADD KEY `Street_Player0_FK` (`id_p`);

--
-- Index pour la table `train_station`
--
ALTER TABLE `train_station`
  ADD PRIMARY KEY (`id_ts`),
  ADD KEY `Train_station_Player_FK` (`id_p`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `assets`
--
ALTER TABLE `assets`
  MODIFY `id_img` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT pour la table `bank`
--
ALTER TABLE `bank`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=214;

--
-- AUTO_INCREMENT pour la table `cartechance`
--
ALTER TABLE `cartechance`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=35;

--
-- AUTO_INCREMENT pour la table `cartefortune`
--
ALTER TABLE `cartefortune`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT pour la table `game`
--
ALTER TABLE `game`
  MODIFY `id_g` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT pour la table `loyers`
--
ALTER TABLE `loyers`
  MODIFY `id_loyer` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=43;

--
-- AUTO_INCREMENT pour la table `player`
--
ALTER TABLE `player`
  MODIFY `id_p` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=210;

--
-- AUTO_INCREMENT pour la table `street`
--
ALTER TABLE `street`
  MODIFY `id_street` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=40;

--
-- AUTO_INCREMENT pour la table `train_station`
--
ALTER TABLE `train_station`
  MODIFY `id_ts` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `player`
--
ALTER TABLE `player`
  ADD CONSTRAINT `Player_Bank_FK` FOREIGN KEY (`id_bank`) REFERENCES `bank` (`id`);

--
-- Contraintes pour la table `players_game`
--
ALTER TABLE `players_game`
  ADD CONSTRAINT `players_game_Game_FK` FOREIGN KEY (`id_g`) REFERENCES `game` (`id_g`),
  ADD CONSTRAINT `players_game_Player0_FK` FOREIGN KEY (`id_p`) REFERENCES `player` (`id_p`);

--
-- Contraintes pour la table `street`
--
ALTER TABLE `street`
  ADD CONSTRAINT `Street_Loyers_FK` FOREIGN KEY (`id_loyer`) REFERENCES `loyers` (`id_loyer`),
  ADD CONSTRAINT `Street_Player0_FK` FOREIGN KEY (`id_p`) REFERENCES `player` (`id_p`);

--
-- Contraintes pour la table `train_station`
--
ALTER TABLE `train_station`
  ADD CONSTRAINT `Train_station_Player_FK` FOREIGN KEY (`id_p`) REFERENCES `player` (`id_p`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
