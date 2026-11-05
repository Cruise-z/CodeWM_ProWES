#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test verifies that we can create a Game instance and call its methods
    // without any runtime errors
    Game game;
    
    // Verify that the game can be constructed
    // (No explicit assertion needed as construction should not throw)
    
    // Verify that start_game and end_game can be called
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule
void test_core_rule() {
    // Test the basic win condition checking functionality
    Rules rules;
    
    // Create a simple board state where player 1 wins
    // Using a 3x3 board represented as a vector of 9 elements
    // 1 = player 1, 2 = player 2, 0 = empty
    
    // Create a winning board for player 1 (horizontal win)
    std::vector<int> board = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    
    // Check if player 1 wins
    assert(rules.check_win(board, 1) == true);
    
    // Check if player 2 doesn't win
    assert(rules.check_win(board, 2) == false);
    
    // Create a board where no one has won yet
    std::vector<int> board_not_won = {1, 2, 0, 0, 0, 0, 0, 0, 0};
    
    // Check that no one wins
    assert(rules.check_win(board_not_won, 1) == false);
    assert(rules.check_win(board_not_won, 2) == false);
    
    std::cout << "Core rule test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol tests..." << std::endl;
    
    test_runtime_wiring();
    test_core_rule();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}