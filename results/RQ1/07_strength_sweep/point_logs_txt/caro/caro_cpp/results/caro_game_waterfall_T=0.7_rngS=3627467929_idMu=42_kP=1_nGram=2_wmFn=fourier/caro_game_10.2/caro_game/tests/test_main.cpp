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
    
    // Create a simple board state where player 1 has won
    // This represents a winning row: X | X | X
    std::vector<int> board = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    
    // Check if player 1 (represented by 1) has won
    bool result = rules.check_win(board, 1);
    assert(result == true);
    
    // Test that player 2 hasn't won in this scenario
    result = rules.check_win(board, 2);
    assert(result == false);
    
    // Test a non-winning scenario
    std::vector<int> non_winning_board = {1, 2, 0, 0, 0, 0, 0, 0, 0};
    result = rules.check_win(non_winning_board, 1);
    assert(result == false);
    
    std::cout << "Core rule test passed\n";
}

int main() {
    try {
        test_runtime_wiring();
        test_core_rule();
        std::cout << "All tests passed successfully!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}