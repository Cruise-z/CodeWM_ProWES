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

    // Test one small core rule: check_win functionality
    {
        Rules rules;
        Player player1;
        Player player2;
        
        // Test that a new game state has no winner
        assert(!rules.check_win());
        
        // Test placing marks and checking win condition
        // This is a simplified test - in a full implementation,
        // we would need to properly integrate player moves with the board state
        // For now, just ensure the function exists and doesn't crash
        try {
            // These calls may not actually affect the win state in this simple test
            // but they verify the interface works
            player1.place_mark(0);
            player2.place_mark(1);
            rules.check_win();  // Should not throw or crash
        } catch (...) {
            std::cerr << "Core rule test failed" << std::endl;
            return 1;
        }
    }

    std::cout << "All tests passed!" << std::endl;
    return 0;
}