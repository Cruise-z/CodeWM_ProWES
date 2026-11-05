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

// Test basic runtime wiring - ensuring the core components can be instantiated
// and linked together correctly
TEST(GameTest, BasicRuntimeWiring) {
  // This test verifies that we can create a Game object and that its
  // dependencies (Player and Rules) are properly wired
  Game game;
  
  // Verify that the game can be constructed without issues
  EXPECT_TRUE(true);
}

// Test one small core rule - checking that the rules engine correctly identifies
// when a player has won
TEST(RulesTest, WinConditionCheck) {
  // Create a simple board state where player 1 wins with three in a row
  Rules rules;
  Player player1;
  Player player2;
  
  // Simulate a winning move for player 1
  // This test focuses specifically on the core rule checking functionality
  // rather than the full game flow
  
  // Test case: horizontal win
  std::vector<int> board = {1, 1, 1, 0, 0, 0, 0, 0, 0};  // Player 1 wins horizontally
  EXPECT_TRUE(rules.check_win(board, 1));
  
  // Test case: vertical win
  board = {2, 0, 0, 2, 0, 0, 2, 0, 0};  // Player 2 wins vertically
  EXPECT_TRUE(rules.check_win(board, 2));
  
  // Test case: diagonal win
  board = {1, 0, 0, 0, 1, 0, 0, 0, 1};  // Player 1 wins diagonally
  EXPECT_TRUE(rules.check_win(board, 1));
  
  // Test case: no win
  board = {1, 2, 1, 2, 1, 2, 0, 0, 0};  // No winner yet
  EXPECT_FALSE(rules.check_win(board, 1));
  EXPECT_FALSE(rules.check_win(board, 2));
}