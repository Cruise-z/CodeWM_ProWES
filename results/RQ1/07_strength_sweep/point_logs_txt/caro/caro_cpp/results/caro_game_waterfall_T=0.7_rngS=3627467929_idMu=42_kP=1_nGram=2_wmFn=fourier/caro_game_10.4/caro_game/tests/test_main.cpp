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

#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <vector>

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
  // Create game instance
  Game game;
  
  // Call start and end game - these should not throw exceptions
  game.start_game();
  game.end_game();
}

// Test one small core rule: check_win functionality
void test_check_win_rule() {
  // Create rules instance
  Rules rules;
  
  // Create players
  Player player1;
  Player player2;
  
  // Test empty board (no win)
  std::vector<int> board_empty = {0, 0, 0, 0, 0, 0, 0, 0, 0};
  assert(rules.check_win(board_empty) == false);
  
  // Test winning row
  std::vector<int> board_win_row = {1, 1, 1, 0, 0, 0, 0, 0, 0};
  assert(rules.check_win(board_win_row) == true);
  
  // Test winning column
  std::vector<int> board_win_col = {1, 0, 0, 1, 0, 0, 1, 0, 0};
  assert(rules.check_win(board_win_col) == true);
  
  // Test winning diagonal
  std::vector<int> board_win_diag = {1, 0, 0, 0, 1, 0, 0, 0, 1};
  assert(rules.check_win(board_win_diag) == true);
  
  // Test non-winning board
  std::vector<int> board_non_win = {1, 2, 1, 2, 1, 2, 2, 1, 2};
  assert(rules.check_win(board_non_win) == false);
}

int main() {
  // Run all tests
  test_runtime_wiring();
  test_check_win_rule();
  
  return 0;
}