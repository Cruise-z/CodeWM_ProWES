/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include <gtest/gtest.h>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, BasicRuntimeWiring) {
  Game game;
  // Just verify the object can be constructed and methods can be called
  // without crashing
  game.start_game();
  game.end_game();
}

// Test one small core rule - verify win condition checking works
TEST(RulesTest, CheckWinCondition) {
  Rules rules;
  Player player1;
  Player player2;

  // Test horizontal win for player1
  // Board positions: 0 1 2
  //                  3 4 5
  //                  6 7 8
  // Player1 marks positions 0, 1, 2 (winning row)
  player1.place_mark(0);
  player2.place_mark(3);
  player1.place_mark(1);
  player2.place_mark(4);
  player1.place_mark(2);

  // Check if player1 has won
  EXPECT_TRUE(rules.check_win());
}