#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_game_initialization() {
    Game game;
    // Just verify the object can be constructed without issues
    assert(true); // Placeholder assertion
}

// Test one small core rule - check_win functionality
void test_check_win() {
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
    
    // Test no win - empty board
    std::vector<std::vector<int>> board5 = {
        {0, 0, 0},
        {0, 0, 0},
        {0, 0, 0}
    };
    assert(rules.check_win(board5, 1) == false);
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    test_game_initialization();
    std::cout << "✓ Game initialization test passed\n";
    
    test_check_win();
    std::cout << "✓ Check win test passed\n";
    
    std::cout << "All tests passed!\n";
    return 0;
}