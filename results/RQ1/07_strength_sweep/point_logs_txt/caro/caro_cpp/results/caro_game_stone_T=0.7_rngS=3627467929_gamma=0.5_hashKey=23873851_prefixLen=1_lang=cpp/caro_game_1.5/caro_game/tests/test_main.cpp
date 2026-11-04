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

    // Test one small core rule: check_win when no moves have been made
    {
        Player player1;
        Player player2;
        Rules rules;
        
        // Initially, there should be no winner
        assert(!rules.check_win());
        
        // Place a mark and check again
        player1.place_mark(0);
        assert(!rules.check_win());
        
        // Place another mark and check again
        player2.place_mark(1);
        assert(!rules.check_win());
        
        std::cout << "All tests passed!" << std::endl;
    }

    return 0;
}