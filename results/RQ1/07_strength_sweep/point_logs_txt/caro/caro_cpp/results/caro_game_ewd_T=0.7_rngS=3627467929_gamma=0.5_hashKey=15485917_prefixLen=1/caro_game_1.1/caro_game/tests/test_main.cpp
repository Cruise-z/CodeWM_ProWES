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

// Test basic runtime wiring
void test_runtime_wiring() {
    Game game;
    // Just ensure the game can be constructed and methods can be called
    // without crashing
    game.start_game();
    game.end_game();
}

// Test one small core rule: checking for a win condition
void test_win_condition() {
    Rules rules;
    
    // Test horizontal win for player 1
    std::vector<int> board = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    assert(rules.check_win(board) == true);
    
    // Test vertical win for player 2
    board = {0, 2, 0, 0, 2, 0, 0, 2, 0};
    assert(rules.check_win(board) == true);
    
    // Test diagonal win for player 1
    board = {1, 0, 0, 0, 1, 0, 0, 0, 1};
    assert(rules.check_win(board) == true);
    
    // Test no win
    board = {1, 2, 1, 2, 1, 2, 0, 0, 0};
    assert(rules.check_win(board) == false);
}

int main() {
    test_runtime_wiring();
    test_win_condition();
    return 0;
}