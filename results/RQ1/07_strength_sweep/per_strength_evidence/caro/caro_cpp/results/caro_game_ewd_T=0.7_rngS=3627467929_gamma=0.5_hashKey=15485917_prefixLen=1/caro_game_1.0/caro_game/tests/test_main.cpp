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

// Test basic runtime wiring - ensuring the Game can be instantiated and methods can be called
TEST(GameTest, BasicRuntimeWiring) {
  Game game;
  // Verify that the game can be started and ended without issues
  game.start_game();
  game.end_game();
}

// Test one small core rule - checking that a player can place a mark
TEST(PlayerTest, PlaceMark) {
  Player player;
  // Verify that a player can place a mark at a position
  // Note: This test assumes the Player class has a method to place a mark
  // Since the interface doesn't specify exact behavior, we're testing the method exists
  // and can be called without throwing exceptions
  EXPECT_NO_THROW(player.place_mark(0));
}

// Test one small core rule - checking win condition
TEST(RulesTest, CheckWin) {
  Rules rules;
  // Verify that the rules object can be created and the check_win method can be called
  // Note: This test assumes the Rules class has a method to check win conditions
  // Since the interface doesn't specify exact behavior, we're testing the method exists
  // and can be called without throwing exceptions
  EXPECT_NO_THROW(rules.check_win());
}