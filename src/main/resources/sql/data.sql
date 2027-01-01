-- Insert Duelists (duelists with email + password can log in)
INSERT INTO duelists (duelist_name, title, birth_date, win_rate, image_url, email, password, role) VALUES
('Maximillion Pegasus', 'Creator', '1972-10-02', 0.66, '/image/yugiohDuelists/MaximillionPegasus.webp', 'maximillion.pegasus@duel.com', '$2b$12$wucuhM.hWu.aL0cA1/kYjOA8WwmSKjLazfPIUrXigPg2XXtpl8vmK', 'ADMIN'),
('Yugi Muto', 'Champion', '1987-06-04', 0.95, '/image/yugiohDuelists/Yugi_muto.webp', 'yugi.muto@duel.com', '$2b$12$NGoaYaJXIz68bzyaRAb3xuSNJdpwN1qFYdG5WRawp6FT8Sq783s8i', 'DUELIST'),
('Seto Kaiba', 'Professional', '1985-10-25', 0.90, '/image/yugiohDuelists/Seto_Kaiba.webp', 'seto.kaiba@duel.com', '$2b$12$gAjNZBjc61c/rnTotTsq3.SghKU5vdDAhFpmoxXiFm/lqp2sZkygK', 'ADMIN'),
('Joey Wheeler', 'Rookie', '1988-01-25', 0.65, '/image/yugiohDuelists/Joey_wheeler.webp', 'joey.wheeler@duel.com', '$2b$12$MfOyQms2MSoguH809umalOPDwcEBh9HIABa9wEQAeJVoISaEAf1rq', 'DUELIST'),
('Mai Valentine', 'Professional', '1974-11-20', 0.50, '/image/yugiohDuelists/MaiKujaku.webp', 'mai.valentine@duel.com', NULL, NULL),
('Marik Ishtar', 'Professional', '1984-12-23', 0.75, '/image/yugiohDuelists/Marik.webp', 'marik.ishtar@duel.com', NULL, NULL),
('Ryo Bakura', 'Professional', '1980-09-02', 0.40, '/image/yugiohDuelists/Ryo2.webp', 'ryo.bakura@duel.com', NULL, NULL),
('Mako Tsunami', 'Rookie', '1980-11-21', 0.50, '/image/yugiohDuelists/Mako_Tsunami.webp', 'mako.tsunami@duel.com', NULL, NULL),
('Bandit Keith', 'FormerChampion', '1971-11-13', 0.33, '/image/yugiohDuelists/Bandit_Keith.webp', 'bandit.keith@duel.com', NULL, NULL),
('Weevil Underwood', 'FormerChampion', '1981-06-21', 0.25, '/image/yugiohDuelists/Weevil_Underwood.webp', 'weevil.underwood@duel.com', NULL, NULL);

-- Insert Cards
INSERT INTO cards (card_name, attack, defense, level, attribute, fusion_or_ritual, release_date, image_url, card_type, artist) VALUES
-- Toon cards
('Toon World', 0, 0, 0, 'SPELL', false, '2002-03-08', '/image/yugiohCards/toon/ToonWorld-SRL-EN-SR-UE-25thAnniversaryEdition.webp', 'NORMAL', NULL),
('Toon Blue-Eyes White Dragon', 3000, 2500, 8, 'LIGHT', false, '2002-03-08', '/image/yugiohCards/toon/BlueEyesToonDragon-LDS1-EN-C-1E.webp', 'NORMAL', NULL),
('Toon Summoned Skull', 2500, 1200, 6, 'DARK', false, '2002-03-08', '/image/yugiohCards/toon/ToonSummonedSkull-LDS1-EN-C-1E.webp', 'NORMAL', NULL),
('Toon Dark Magician Girl', 2000, 1700, 6, 'DARK', false, '2003-06-06', '/image/yugiohCards/toon/ToonDarkMagicianGirl-LDS1-EN-C-1E.webp', 'NORMAL', NULL),
('Relinquished', 0, 0, 1, 'DARK', true, '2002-03-08', '/image/yugiohCards/toon/Relinquished-LDS1-EN-C-1E.webp', 'NORMAL', NULL),
-- Magician cards
('Dark Magician', 2500, 2100, 7, 'DARK', false, '1999-03-08', '/image/yugiohCards/magician/DarkMagician-SBC2-NA-C-1E.webp', 'SPECIAL', 'Kazuki Takahashi'),
('Dark Magician Girl', 2000, 1700, 6, 'DARK', false, '2000-06-01', '/image/yugiohCards/magician/DarkMagicianGirl-STAX-EN-C-1E.webp', 'SPECIAL', 'Kazuki Takahashi'),
('Summoned Skull', 2500, 1200, 6, 'DARK', false, '1999-03-08', '/image/yugiohCards/magician/SummonedSkull-SBC1-EN-ScR-1E.webp', 'NORMAL', NULL),
('Black Luster Soldier', 3000, 2500, 8, 'LIGHT', true, '2002-07-15', '/image/yugiohCards/magician/BlackLusterSoldier-STP3-EN-SR-UE.webp', 'SPECIAL', 'Kazuki Takahashi'),
('Kuriboh', 300, 200, 1, 'DARK', false, '1999-03-08', '/image/yugiohCards/magician/Kuriboh-MRD-EN-SR-UE-25thAnniversaryEdition.webp', 'NORMAL', NULL),
-- Dragon cards
('Blue-Eyes White Dragon', 3000, 2500, 8, 'LIGHT', false, '1999-03-08', '/image/yugiohCards/dragon/BlueEyesWhiteDragon-RA04-EN-PlScR-1E.webp', 'SPECIAL', 'Kazuki Takahashi'),
('Blue-Eyes Ultimate Dragon', 4500, 3800, 12, 'LIGHT', true, '2002-07-01', '/image/yugiohCards/dragon/BlueEyesUltimateDragon-KC01-EN-UR-UE.webp', 'SPECIAL', 'Kazuki Takahashi'),
('Kaiser Seahorse', 1700, 1650, 4, 'LIGHT', false, '2002-03-08', '/image/yugiohCards/dragon/KaiserSeaHorse-SGX2-EN-C-1E.webp', 'NORMAL', NULL),
('Saggi the Dark Clown', 600, 1500, 3, 'DARK', false, '2002-03-08', '/image/yugiohCards/dragon/SaggitheDarkClown-DPKB-EN-C-UE.webp', 'NORMAL', NULL),
('Vorse Raider', 1900, 1200, 4, 'DARK', false, '2002-03-08', '/image/yugiohCards/dragon/VorseRaider-LCKC-EN-UR-1E.webp', 'NORMAL', NULL),
-- Warrior cards
('Red-Eyes Black Dragon', 2400, 2000, 7, 'DARK', false, '1999-03-08', '/image/yugiohCards/warrior/RedEyesBlackDragon-MP24-EN-PScR-1E.webp', 'NORMAL', NULL),
('Flame Swordsman', 1800, 1600, 5, 'FIRE', true, '1999-03-08', '/image/yugiohCards/warrior/FlameSwordsman-SBC1-EN-C-1E.webp', 'NORMAL', NULL),
('Time Wizard', 500, 400, 2, 'LIGHT', false, '1999-03-08', '/image/yugiohCards/warrior/TimeWizard-SBC1-EN-C-1E.webp', 'NORMAL', NULL),
('Jinzo', 2400, 1500, 6, 'DARK', false, '2002-03-08', '/image/yugiohCards/warrior/Jinzo-SBC1-EN-C-1E.webp', 'NORMAL', NULL),
('Gearfried the Iron Knight', 1800, 1600, 4, 'EARTH', false, '2002-03-08', '/image/yugiohCards/warrior/GearfriedtheIronKnight-SBC1-EN-C-1E.webp', 'NORMAL', NULL),
-- Harpie cards
('Harpie Lady', 1300, 1400, 4, 'WIND', false, '1999-03-08', '/image/yugiohCards/harpie/HarpieLady-DPBC-EN-C-1E.webp', 'NORMAL', NULL),
('Harpie Lady Sisters', 1950, 2100, 6, 'WIND', false, '2000-06-01', '/image/yugiohCards/harpie/HarpieLadySisters-LED4-EN-C-1E.webp', 'NORMAL', NULL),
('Harpie''s Pet Dragon', 2000, 2500, 7, 'WIND', false, '2002-03-08', '/image/yugiohCards/harpie/HarpiesPetBabyDragon-LCJW-EN-C-1E.webp', 'NORMAL', NULL),
('Cyber Harpie Lady', 1800, 1300, 4, 'WIND', false, '2003-06-01', '/image/yugiohCards/harpie/CyberHarpieLady-LCJW-EN-C-1E.webp', 'NORMAL', NULL),
('Elegant Egotist', 0, 0, 0, 'SPELL', false, '2002-03-08', '/image/yugiohCards/harpie/ElegantEgotist-SS02-EN-C-1E.webp', 'NORMAL', NULL),
-- Egyptian God cards
('The Winged Dragon of Ra', 0, 0, 10, 'DIVINE', true, '2004-01-01', '/image/yugiohCards/egyptiangod/TheWingedDragonofRa-KICO-EN-UR-1E.webp', 'NORMAL', NULL),
('Lava Golem', 3000, 2500, 8, 'FIRE', false, '2002-03-08', '/image/yugiohCards/egyptiangod/LavaGolem-RA01-EN-CR-1E.webp', 'NORMAL', NULL),
('Gil Garth', 1800, 1200, 4, 'DARK', false, '2002-03-08', '/image/yugiohCards/egyptiangod/GilGarth-SS05-EN-C-1E.webp', 'NORMAL', NULL),
('Masked Beast Des Gardius', 3300, 2500, 8, 'DARK', false, '2002-03-08', '/image/yugiohCards/egyptiangod/MaskedBeastDesGardius-SBCB-EN-C-1E.webp', 'NORMAL', NULL),
('Revival Jam', 1500, 500, 4, 'WATER', false, '2002-03-08', '/image/yugiohCards/egyptiangod/RevivalJam-LCJW-EN-C-1E.webp', 'NORMAL', NULL),
-- Occult cards
('Dark Necrofear', 2200, 2800, 8, 'DARK', true, '2002-03-08', '/image/yugiohCards/occult/DarkNecrofear-LDS3-EN-UR-1E.webp', 'NORMAL', NULL),
('Destiny Board', 0, 0, 0, 'SPELL', false, '2002-03-08', '/image/yugiohCards/occult/DestinyBoard-LDS3-EN-C-1E.webp', 'NORMAL', NULL),
('Dark Ruler Ha Des', 2450, 1600, 6, 'DARK', false, '2003-06-01', '/image/yugiohCards/occult/DarkRulerHaDes-SGX3-EN-C-1E.webp', 'NORMAL', NULL),
('Headless Knight', 1450, 1700, 4, 'DARK', false, '2002-03-08', '/image/yugiohCards/occult/HeadlessKnight-SS05-EN-C-1E.webp', 'NORMAL', NULL),
('Earl of Demise', 2000, 1700, 5, 'DARK', false, '2002-03-08', '/image/yugiohCards/occult/TheEarlofDemise-SS05-EN-C-1E.webp', 'NORMAL', NULL),
-- Ocean cards
('The Legendary Fisherman', 1850, 1600, 5, 'WATER', false, '2002-03-08', '/image/yugiohCards/ocean/TheLegendaryFisherman-SBC1-EN-ScR-1E.webp', 'NORMAL', NULL),
('Fortress Whale', 2350, 2150, 7, 'WATER', false, '2002-03-08', '/image/yugiohCards/ocean/FortressWhale-SBC1-EN-C-1E.webp', 'NORMAL', NULL),
('Amphibian Beast', 2400, 2000, 6, 'WATER', false, '2002-03-08', '/image/yugiohCards/ocean/AmphibianBeast-DB1-EN-C-UE.webp', 'NORMAL', NULL),
('Kairyu-Shin', 1800, 1500, 5, 'WATER', false, '2002-03-08', '/image/yugiohCards/ocean/KairyuShin-SBTK-EN-C-1E.webp', 'NORMAL', NULL),
('Tornado Wall', 0, 0, 0, 'TRAP', false, '2002-03-08', '/image/yugiohCards/ocean/TornadoWall-SBC1-EN-C-1E.webp', 'NORMAL', NULL),
-- Machine cards
('Barrel Dragon', 2600, 2200, 7, 'DARK', false, '2002-03-08', '/image/yugiohCards/machine/BarrelDragon-MRD-EN-UR-UE-25thAnniversaryEdition.webp', 'NORMAL', NULL),
('Slot Machine', 2000, 2300, 7, 'DARK', false, '2002-03-08', '/image/yugiohCards/machine/SlotMachine-LCJW-EN-C-1E.webp', 'NORMAL', NULL),
('Blowback Dragon', 2300, 1200, 6, 'DARK', false, '2003-06-01', '/image/yugiohCards/machine/BlowbackDragon-OP07-EN-C-UE.webp', 'NORMAL', NULL),
('Launcher Spider', 2200, 2500, 7, 'DARK', false, '2002-03-08', '/image/yugiohCards/machine/LauncherSpider-STAS-EN-C-1E.webp', 'NORMAL', NULL),
('Metalzoa', 3000, 2300, 8, 'DARK', false, '2002-03-08', '/image/yugiohCards/machine/Metalzoa-LCJW-EN-C-1E.webp', 'NORMAL', NULL),
-- Insect cards
('Great Moth', 2600, 2500, 8, 'EARTH', false, '2002-03-08', '/image/yugiohCards/insect/GreatMoth-MRD-NA-R-UE-Reprint.webp', 'NORMAL', NULL),
('Insect Queen', 2200, 2400, 7, 'EARTH', false, '2002-03-08', '/image/yugiohCards/insect/InsectQueen-SS03-EN-C-1E.webp', 'NORMAL', NULL),
('Parasite Paracide', 500, 300, 2, 'EARTH', false, '2002-03-08', '/image/yugiohCards/insect/ParasiteParacide-SBC1-EN-ScR-1E.webp', 'NORMAL', NULL),
('Cocoon of Evolution', 0, 2000, 3, 'EARTH', false, '2002-03-08', '/image/yugiohCards/insect/CocoonofEvolution-SS03-EN-C-1E.webp', 'NORMAL', NULL),
('Perfectly Ultimate Great Moth', 3500, 3000, 8, 'EARTH', false, '2003-06-01', '/image/yugiohCards/insect/PerfectlyUltimateGreatMoth-STP2-EN-UR-UE.webp', 'NORMAL', NULL);

-- Insert Decks
INSERT INTO decks (deck_name, created_on, archetype, duelist_id) VALUES
('Toon Deck', '2024-01-01', 'Spellcaster', 1),
('Magician Deck', '2024-02-01', 'Spellcaster', 2),
('Dragon Deck', '2024-03-01', 'Dragon', 3),
('Warrior Deck', '2024-04-01', 'Warrior', 4),
('Harpie Deck', '2024-05-01', 'Warrior', 5),
('Egyptian God Deck', '2024-06-01', 'Divine', 6),
('Occult Deck', '2024-07-01', 'Zombie', 7),
('Ocean Deck', '2024-08-01', 'Water', 8),
('Machine Deck', '2024-09-01', 'Machine', 9),
('Insect Deck', '2024-10-01', 'Insect', 10),
('Backup Toon Deck', '2024-01-15', 'Spellcaster', 1),
('Side Deck', '2024-02-15', 'Spellcaster', 2),
('Kaiba Corp Deck', '2024-03-15', 'Dragon', 3),
('Luck Plus Deck', '2024-04-15', 'Warrior', 4);

-- Toon Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5);

-- Magician Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(2, 6), (2, 7), (2, 8), (2, 9), (2, 10);

-- Dragon Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(3, 11), (3, 12), (3, 13), (3, 14), (3, 15);

-- Warrior Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(4, 16), (4, 17), (4, 18), (4, 19), (4, 20);

-- Harpie Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(5, 21), (5, 22), (5, 23), (5, 24), (5, 25);

-- Egyptian God Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(6, 26), (6, 27), (6, 28), (6, 29), (6, 30);

-- Occult Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(7, 31), (7, 32), (7, 33), (7, 34), (7, 35);

-- Ocean Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(8, 36), (8, 37), (8, 38), (8, 39), (8, 40);

-- Machine Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(9, 41), (9, 42), (9, 43), (9, 44), (9, 45);

-- Insect Deck
INSERT INTO deck_card (deck_id, card_id) VALUES
(10, 46), (10, 47), (10, 48), (10, 49), (10, 50);

-- Backup Toon Deck (Pegasus)
INSERT INTO deck_card (deck_id, card_id) VALUES
(11, 1), (11, 2), (11, 5);

-- Side Deck (Yugi)
INSERT INTO deck_card (deck_id, card_id) VALUES
(12, 10), (12, 6), (12, 7);

-- Kaiba Corp Deck (Kaiba)
INSERT INTO deck_card (deck_id, card_id) VALUES
(13, 11), (13, 13), (13, 15);

-- Luck Plus Deck (Joey)
INSERT INTO deck_card (deck_id, card_id) VALUES
(14, 16), (14, 18), (14, 20);
