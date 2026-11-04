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
    // Just verify the object can be constructed and methods can be called
    // without crashing
    game.start_game();
    game.end_game();
}

// Test one small core rule: checking for a win condition
void test_win_condition() {
    Rules rules;
    
    // Test horizontal win for player 1
    Player player1(1);
    Player player2(2);
    
    // Simulate a board state where player 1 wins horizontally
    // Board positions: 0 1 2
    //                  3 4 5  
    //                  6 7 8
    // Winning line: positions 0, 1, 2
    // We'll directly test the rules logic
    
    // Create a simple board representation for testing
    // This is a simplified test - in a real scenario we'd have a more 
    // comprehensive board state management
    int board[9] = {0}; // Empty board
    
    // Place marks for player 1 in winning positions
    board[0] = 1;
    board[1] = 1;
    board[2] = 1;
    
    // Check if player 1 wins (should return true)
    assert(rules.check_win(board, 1) == true);
    
    // Reset board
    for (int i = 0; i < 9; i++) {
        board[i] = 0;
    }
    
    // Place marks for player 2 in winning positions
    board[0] = 2;
    board[1] = 2;
    board[2] = 2;
    
    // Check if player 2 wins (should return true)
    assert(rules.check_win(board, 2) == true);
    
    // Reset board
    for (int i = 0; i < 9; i++) {
        board[i] = 0;
    }
    
    // No win condition (empty board)
    assert(rules.check_win(board, 1) == false);
    
    // No win condition (partial board)
    board[0] = 1;
    board[4] = 1;
    board[8] = 1;
    assert(rules.check_win(board, 1) == false); // Not a straight line
}

int main() {
    test_runtime_wiring();
    test_win_condition();
    return 0;
}