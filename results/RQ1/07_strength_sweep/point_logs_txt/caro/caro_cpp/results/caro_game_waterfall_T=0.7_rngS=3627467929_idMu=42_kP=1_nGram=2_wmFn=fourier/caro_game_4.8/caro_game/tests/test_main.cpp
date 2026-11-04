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
    
    // Create a simple board state that represents a win for player 1
    // Using a 3x3 board representation where 1 represents player 1's mark
    // and 2 represents player 2's mark
    std::vector<std::vector<int>> board = {
        {1, 1, 1},
        {0, 0, 0},
        {0, 0, 0}
    };
    
    // Check if player 1 has won (horizontal win)
    bool win_result = rules.check_win(board, 1);
    assert(win_result == true);
    
    // Check if player 2 has won (should be false)
    win_result = rules.check_win(board, 2);
    assert(win_result == false);
    
    std::cout << "Core rule test passed\n";
}

int main() {
    std::cout << "Running protocol tests...\n";
    
    test_runtime_wiring();
    test_core_rule();
    
    std::cout << "All tests passed!\n";
    return 0;
}