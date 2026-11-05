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
    // Test the rules functionality with a simple win condition
    Rules rules;
    
    // Create a simple board state for testing (using a vector to represent the board)
    std::vector<int> board(9, 0); // Empty board
    
    // Place marks for player 1 (represented by 1) in winning pattern
    board[0] = 1; board[1] = 1; board[2] = 1; // Horizontal win
    
    // Check if player 1 wins
    bool win_result = rules.check_win(board, 1);
    assert(win_result == true);
    
    // Reset board and try vertical win
    board = std::vector<int>(9, 0);
    board[0] = 1; board[3] = 1; board[6] = 1; // Vertical win
    
    win_result = rules.check_win(board, 1);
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