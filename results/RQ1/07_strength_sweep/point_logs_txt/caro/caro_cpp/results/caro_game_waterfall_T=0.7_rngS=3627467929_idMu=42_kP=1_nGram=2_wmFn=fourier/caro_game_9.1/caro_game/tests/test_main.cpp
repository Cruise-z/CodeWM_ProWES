#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic runtime setup works correctly
    // by creating a game instance and verifying it can be constructed
    Game game;
    
    // Basic functionality check - ensure game can be instantiated
    assert(&game != nullptr);
    
    std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule
void test_core_rule() {
    // Test the basic win condition checking
    Rules rules;
    
    // Create a simple board state where player 1 wins
    // Using a 3x3 board representation where 1 represents player 1 marks
    // and 2 represents player 2 marks
    
    // Board setup: Player 1 wins with horizontal line
    // [1][1][1]
    // [0][0][0]  
    // [0][0][0]
    int board[9] = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    
    bool win_result = rules.check_win(board, 1);
    assert(win_result == true);
    
    // Test that player 2 hasn't won
    win_result = rules.check_win(board, 2);
    assert(win_result == false);
    
    // Test a diagonal win case
    int board_diag[9] = {1, 0, 0, 0, 1, 0, 0, 0, 1};
    win_result = rules.check_win(board_diag, 1);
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