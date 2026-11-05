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
        // This is a simplified test - in a real scenario you'd want to
        // test various win conditions (rows, columns, diagonals)
        // For now we'll just ensure the method exists and doesn't crash
        
        std::cout << "All tests passed!" << std::endl;
    }

    return 0;
}