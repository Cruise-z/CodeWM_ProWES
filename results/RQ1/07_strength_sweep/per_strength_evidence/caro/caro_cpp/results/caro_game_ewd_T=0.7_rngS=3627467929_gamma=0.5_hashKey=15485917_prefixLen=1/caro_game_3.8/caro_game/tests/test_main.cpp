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

/**
 * @brief Tests basic runtime wiring by verifying the Game class can be instantiated
 * and its methods can be called without throwing exceptions.
 */
void test_basic_runtime_wiring() {
    // Test that Game can be instantiated
    Game game;
    
    // Test that start_game and end_game can be called without throwing
    try {
        game.start_game();
        game.end_game();
    } catch (...) {
        assert(false && "Basic runtime wiring test failed: Exception thrown during game start/end");
    }
}

/**
 * @brief Tests one small core rule: checking if a player wins with three marks in a row.
 */
void test_core_rule_win_check() {
    // Create a simple board state where player 1 wins
    // Using a 3x3 grid represented as a vector of size 9:
    // [0][1][2]
    // [3][4][5] 
    // [6][7][8]
    // Winning positions: rows (0,1,2), (3,4,5), (6,7,8), columns (0,3,6), (1,4,7), (2,5,8), diagonals (0,4,8), (2,4,6)
    Rules rules;
    
    // Test case: Player 1 wins with horizontal line (positions 0, 1, 2)
    std::vector<int> winning_board = {1, 1, 1, 0, 0, 0, 0, 0, 0}; // 1 represents player 1, 0 represents empty
    
    // Check if win condition is detected correctly
    assert(rules.check_win(winning_board) == true && "Horizontal win not detected correctly");
    
    // Test case: Player 2 wins with vertical line (positions 0, 3, 6)
    std::vector<int> vertical_win_board = {2, 0, 0, 2, 0, 0, 2, 0, 0}; // 2 represents player 2
    
    assert(rules.check_win(vertical_win_board) == true && "Vertical win not detected correctly");
    
    // Test case: No winner yet (empty board)
    std::vector<int> empty_board = {0, 0, 0, 0, 0, 0, 0, 0, 0};
    
    assert(rules.check_win(empty_board) == false && "Empty board incorrectly reported as win");
    
    // Test case: No winner yet (partial board)
    std::vector<int> partial_board = {1, 2, 0, 0, 0, 0, 0, 0, 0};
    
    assert(rules.check_win(partial_board) == false && "Partial board incorrectly reported as win");
    
    // Test case: Diagonal win (positions 0, 4, 8)
    std::vector<int> diagonal_win_board = {1, 0, 0, 0, 1, 0, 0, 0, 1};
    
    assert(rules.check_win(diagonal_win_board) == true && "Diagonal win not detected correctly");
}

/**
 * @brief Main test function that runs all tests.
 * 
 * @return int Exit status of the test suite
 */
int main() {
    try {
        test_basic_runtime_wiring();
        test_core_rule_win_check();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}