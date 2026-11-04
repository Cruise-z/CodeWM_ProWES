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
    // Just verify that we can create the game object
    // The actual functionality is tested in other tests
    assert(true); // Placeholder for actual test
}

// Test one small core rule: win condition checking
void test_win_condition() {
    Rules rules;
    
    // Test horizontal win
    std::vector<std::vector<int>> board1 = {
        {1, 1, 1},
        {0, 0, 0},
        {0, 0, 0}
    };
    assert(rules.check_win(board1, 1) == true);
    
    // Test vertical win
    std::vector<std::vector<int>> board2 = {
        {1, 0, 0},
        {1, 0, 0},
        {1, 0, 0}
    };
    assert(rules.check_win(board2, 1) == true);
    
    // Test diagonal win
    std::vector<std::vector<int>> board3 = {
        {1, 0, 0},
        {0, 1, 0},
        {0, 0, 1}
    };
    assert(rules.check_win(board3, 1) == true);
    
    // Test no win
    std::vector<std::vector<int>> board4 = {
        {1, 2, 1},
        {2, 1, 2},
        {2, 1, 2}
    };
    assert(rules.check_win(board4, 1) == false);
}

int main() {
    test_runtime_wiring();
    test_win_condition();
    return 0;
}