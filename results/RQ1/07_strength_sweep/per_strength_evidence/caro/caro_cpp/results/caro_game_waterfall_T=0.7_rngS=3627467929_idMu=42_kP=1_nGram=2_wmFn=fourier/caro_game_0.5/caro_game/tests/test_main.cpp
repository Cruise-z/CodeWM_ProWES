#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Just verify the object can be constructed and methods can be called
        // without throwing exceptions
        try {
            game.start_game();
            game.end_game();
        } catch (...) {
            std::cerr << "Runtime wiring test failed" << std::endl;
            return 1;
        }
    }

    // Test one small core rule - check_win functionality
    {
        Player player1;
        Player player2;
        Rules rules;

        // Test empty board (should not have winner)
        assert(!rules.check_win({0, 0, 0, 0, 0, 0, 0, 0, 0}));

        // Test horizontal win
        assert(rules.check_win({1, 1, 1, 0, 0, 0, 0, 0, 0}));

        // Test vertical win
        assert(rules.check_win({1, 0, 0, 1, 0, 0, 1, 0, 0}));

        // Test diagonal win
        assert(rules.check_win({1, 0, 0, 0, 1, 0, 0, 0, 1}));

        // Test no win condition
        assert(!rules.check_win({1, 2, 1, 2, 1, 2, 2, 1, 2}));

        std::cout << "All core rule tests passed!" << std::endl;
    }

    return 0;
}