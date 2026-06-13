-- ============================================================
-- Seed data for Pakistan Cricket Team Data Analysis application
-- ============================================================

-- ---------------------------
-- Players
-- ---------------------------
INSERT INTO players (id, name, role, batting_style, bowling_style, date_of_birth, jersey_number, is_active) VALUES
  (1, 'Babar Azam',        'BATSMAN',       'Right-hand bat', NULL,                       '1994-10-15', 56, true),
  (2, 'Mohammad Rizwan',   'WICKET_KEEPER', 'Right-hand bat', NULL,                       '1992-06-01', 1,  true),
  (3, 'Shaheen Afridi',    'BOWLER',        'Left-hand bat',  'Left-arm fast',            '2000-04-06', 10, true),
  (4, 'Shadab Khan',       'ALL_ROUNDER',   'Right-hand bat', 'Right-arm leg break',      '1998-10-04', 32, true),
  (5, 'Fakhar Zaman',      'BATSMAN',       'Left-hand bat',  NULL,                       '1990-04-10', 23, true),
  (6, 'Naseem Shah',       'BOWLER',        'Right-hand bat', 'Right-arm fast',           '2003-02-15', 90, true),
  (7, 'Imam-ul-Haq',       'BATSMAN',       'Left-hand bat',  NULL,                       '1995-12-30', 12, true),
  (8, 'Haris Rauf',        'BOWLER',        'Right-hand bat', 'Right-arm fast',           '1993-11-07', 14, true);

-- ---------------------------
-- Matches
-- ---------------------------
INSERT INTO matches (id, opponent, venue, match_date, format, result, pakistan_score, opponent_score) VALUES
  (1, 'India',       'Narendra Modi Stadium, Ahmedabad', '2023-10-14', 'ODI',  'LOSS', 191, 192),
  (2, 'New Zealand', 'Bay Oval, Mount Maunganui',         '2024-01-12', 'T20I', 'WIN',  158, 132),
  (3, 'Australia',   'Gaddafi Stadium, Lahore',           '2022-03-25', 'TEST', 'DRAW', 556, 391),
  (4, 'England',     'Edgbaston, Birmingham',             '2024-05-22', 'ODI',  'WIN',  280, 245),
  (5, 'Sri Lanka',   'National Stadium, Karachi',         '2024-07-18', 'T20I', 'WIN',  175, 120);

-- ---------------------------
-- Performances
-- ---------------------------
INSERT INTO performances (id, player_id, match_id, runs_scored, balls_faced, fours, sixes, was_out, overs_bowled, runs_conceded, wickets_taken, catches) VALUES
  -- Match 1: Pakistan vs India (ODI, LOSS)
  (1, 1, 1, 50, 65, 5, 0, true,  0.0, 0,  0, 0),
  (2, 2, 1, 49, 63, 4, 1, true,  0.0, 0,  0, 1),
  (3, 3, 1, 5,  8,  1, 0, false, 9.0, 60, 1, 0),
  (4, 6, 1, 0,  0,  0, 0, false, 10.0, 50, 1, 0),

  -- Match 2: Pakistan vs New Zealand (T20I, WIN)
  (5, 1, 2, 65, 44, 7, 1, false, 0.0, 0,  0, 0),
  (6, 5, 2, 38, 25, 4, 2, true,  0.0, 0,  0, 0),
  (7, 4, 2, 12, 9,  1, 0, false, 4.0, 28, 2, 1),
  (8, 3, 2, 0,  0,  0, 0, false, 4.0, 22, 3, 0),

  -- Match 3: Pakistan vs Australia (TEST, DRAW)
  (9,  1, 3, 196, 295, 21, 0, true,  0.0, 0,  0, 0),
  (10, 7, 3, 121, 240, 13, 1, true,  0.0, 0,  0, 0),
  (11, 3, 3, 31,  50,  3, 1, false, 28.0, 88, 4, 0),
  (12, 4, 3, 45,  60,  4, 0, true,  35.0, 102, 2, 2),

  -- Match 4: Pakistan vs England (ODI, WIN)
  (13, 2, 4, 88, 90, 8, 2, false, 0.0, 0, 0, 1),
  (14, 5, 4, 75, 70, 9, 1, true,  0.0, 0, 0, 0),
  (15, 8, 4, 8,  6,  1, 0, false, 10.0, 45, 3, 0),
  (16, 6, 4, 0,  0,  0, 0, false, 9.0,  40, 2, 0),

  -- Match 5: Pakistan vs Sri Lanka (T20I, WIN)
  (17, 1, 5, 70, 48, 6, 3, false, 0.0, 0, 0, 0),
  (18, 2, 5, 45, 30, 3, 2, true,  0.0, 0, 0, 0),
  (19, 8, 5, 5,  4,  1, 0, false, 4.0, 18, 3, 1),
  (20, 4, 5, 10, 8,  1, 0, false, 4.0, 25, 1, 0);

-- Reset H2 identity generators so application-generated IDs continue after seed data
ALTER TABLE players ALTER COLUMN id RESTART WITH 9;
ALTER TABLE matches ALTER COLUMN id RESTART WITH 6;
ALTER TABLE performances ALTER COLUMN id RESTART WITH 21;
