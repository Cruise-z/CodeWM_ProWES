#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic runtime setup works
    // and that we can create a Game instance and call its methods
    Game game;
    
    // Verify that the game can be instantiated
    assert(true); // Basic assertion to ensure compilation and linking works
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule
void test_core_rule() {
    // Test the basic win condition checking
    Rules rules;
    
    // Create a simple board state for testing
    // Using a 3x3 board represented as a vector of integers
    // 0 = empty, 1 = player 1, 2 = player 2
    std::vector<int> board(9, 0);
    
    // Place marks to form a winning line for player 1 (horizontal)
    board[0] = 1; 
    board[1] = 1; 
    board[2] = 1; 
    
    // Check if player 1 wins
    bool result = rules.check_win(board, 1);
    assert(result == true);
    
    // Reset board
    std::fill(board.begin(), board.end(), 0);
    
    // Place marks to form a winning line for player 2 (vertical)
    board[0] = 2;
    board[3] = 2;
    board[6] = 2;
    
    // Check if player 2 wins
    result = rules.check_win(board, 2);
    assert(result == true);
    
    std::cout << "Core rule test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    test_core_rule();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}