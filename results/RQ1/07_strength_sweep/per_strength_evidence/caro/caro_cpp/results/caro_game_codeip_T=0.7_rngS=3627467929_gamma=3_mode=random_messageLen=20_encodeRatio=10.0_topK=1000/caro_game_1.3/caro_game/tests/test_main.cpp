#include <cassert>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    Game game;
    // Just verify the object can be constructed and methods can be called
    // without throwing exceptions
    try {
        game.start_game();
        game.end_game();
    } catch (...) {
        assert(false && "Runtime wiring test failed");
    }
}

// Test one small core rule - checking win condition
void test_win_condition() {
    Rules rules;
    
    // Test horizontal win for X
    std::vector<std::vector<int>> board1 = {
        {1, 1, 1},  // X wins horizontally
        {0, 2, 2},
        {0, 0, 0}
    };
    assert(rules.check_win(board1) == 1);  // X wins
    
    // Test vertical win for O
    std::vector<std::vector<int>> board2 = {
        {1, 2, 0},
        {1, 2, 0},
        {1, 0, 2}
    };
    assert(rules.check_win(board2) == 2);  // O wins
    
    // Test diagonal win for X
    std::vector<std::vector<int>> board3 = {
        {1, 2, 0},
        {0, 1, 2},
        {0, 0, 1}
    };
    assert(rules.check_win(board3) == 1);  // X wins
    
    // Test no winner
    std::vector<std::vector<int>> board4 = {
        {1, 2, 1},
        {2, 1, 2},
        {2, 1, 2}
    };
    assert(rules.check_win(board4) == 0);  // No winner
    
    // Test draw (board full, no winner)
    std::vector<std::vector<int>> board5 = {
        {1, 2, 1},
        {2, 1, 2},
        {2, 1, 2}
    };
    assert(rules.check_win(board5) == 0);  // No winner
}

int main() {
    test_runtime_wiring();
    test_win_condition();
    return 0;
}