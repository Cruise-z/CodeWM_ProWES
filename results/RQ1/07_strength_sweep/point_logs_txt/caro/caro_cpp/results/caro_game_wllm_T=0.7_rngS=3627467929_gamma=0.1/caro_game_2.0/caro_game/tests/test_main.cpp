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
    std::vector<int> board_horizontal = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    assert(rules.check_win(board_horizontal, 1) == true);
    
    // Test vertical win
    std::vector<int> board_vertical = {1, 0, 0, 1, 0, 0, 1, 0, 0};
    assert(rules.check_win(board_vertical, 1) == true);
    
    // Test diagonal win
    std::vector<int> board_diagonal = {1, 0, 0, 0, 1, 0, 0, 0, 1};
    assert(rules.check_win(board_diagonal, 1) == true);
    
    // Test no win
    std::vector<int> board_no_win = {1, 2, 0, 0, 1, 0, 0, 0, 2};
    assert(rules.check_win(board_no_win, 1) == false);
    
    // Test draw (no winner, board full)
    std::vector<int> board_full = {1, 2, 1, 2, 1, 2, 2, 1, 2};
    assert(rules.check_win(board_full, 1) == false);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_game_initialization();
    test_check_win();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}