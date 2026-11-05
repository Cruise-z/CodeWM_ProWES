#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic runtime setup works correctly
    // by creating a game instance and calling start and end game methods
    Game game;
    
    // These calls should not throw exceptions and should complete successfully
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule
void test_core_rule() {
    // Test the basic win condition checking functionality
    Rules rules;
    
    // Create a simple board state where player 1 has won
    // Using a 3x3 board represented as a vector of integers
    // 1 = player 1 mark, 2 = player 2 mark, 0 = empty cell
    std::vector<int> board = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    
    // Check if player 1 has won (horizontal win)
    bool win_result = rules.check_win(board, 1);
    assert(win_result == true);
    
    // Check if player 2 has won (should be false)
    win_result = rules.check_win(board, 2);
    assert(win_result == false);
    
    // Test a vertical win case
    std::vector<int> vertical_board = {1, 0, 0, 1, 0, 0, 1, 0, 0};
    win_result = rules.check_win(vertical_board, 1);
    assert(win_result == true);
    
    // Test a diagonal win case
    std::vector<int> diagonal_board = {1, 0, 0, 0, 1, 0, 0, 0, 1};
    win_result = rules.check_win(diagonal_board, 1);
    assert(win_result == true);
    
    std::cout << "Core rule test passed\n";
}

int main() {
    std::cout << "Running protocol tests...\n";
    
    test_runtime_wiring();
    test_core_rule();
    
    std::cout << "All tests passed!\n";
    return 0;
}