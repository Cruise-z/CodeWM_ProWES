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

// Test one small core rule: win condition check
void test_win_condition() {
    Rules rules;
    
    // Test horizontal win for X
    std::vector<std::vector<int>> board_x_win = {
        {1, 1, 1},
        {0, 0, 0},
        {0, 0, 0}
    };
    assert(rules.check_win(board_x_win) == true);
    
    // Test vertical win for O
    std::vector<std::vector<int>> board_o_win = {
        {0, 2, 0},
        {0, 2, 0},
        {0, 2, 0}
    };
    assert(rules.check_win(board_o_win) == true);
    
    // Test no win condition
    std::vector<std::vector<int>> board_no_win = {
        {1, 2, 1},
        {2, 1, 2},
        {2, 1, 2}
    };
    assert(rules.check_win(board_no_win) == false);
    
    // Test diagonal win
    std::vector<std::vector<int>> board_diag_win = {
        {2, 0, 0},
        {0, 2, 0},
        {0, 0, 2}
    };
    assert(rules.check_win(board_diag_win) == true);
}

int main() {
    test_runtime_wiring();
    test_win_condition();
    return 0;
}