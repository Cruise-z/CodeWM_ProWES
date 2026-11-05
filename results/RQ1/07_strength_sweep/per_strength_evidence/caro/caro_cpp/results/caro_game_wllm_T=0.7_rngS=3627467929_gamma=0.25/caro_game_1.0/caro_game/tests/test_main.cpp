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

#include <cassert>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
  Game game;
  // Verify that start_game and end_game can be called without crashing
  game.start_game();
  game.end_game();
}

// Test one small core rule - check that placing a mark works correctly
void test_place_mark() {
  Player player;
  // Test that we can place a mark at position 0
  player.place_mark(0);
  
  // Note: This test doesn't verify the actual internal state of the player,
  // since that's not exposed through the interface. It just verifies that
  // the method call doesn't crash.
}

// Test game rules - simple win condition check
void test_check_win() {
  Rules rules;
  // Test that check_win returns false when no win condition is met
  // (This is a basic sanity check, actual win detection would need more setup)
  assert(!rules.check_win());
}

int main() {
  test_runtime_wiring();
  test_place_mark();
  test_check_win();
  return 0;
}