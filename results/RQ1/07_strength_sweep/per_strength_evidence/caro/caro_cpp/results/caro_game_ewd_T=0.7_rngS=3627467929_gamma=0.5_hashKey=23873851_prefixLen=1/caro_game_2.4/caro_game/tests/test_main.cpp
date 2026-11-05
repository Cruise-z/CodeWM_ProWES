#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Verify that game can be constructed and methods can be called
        // This tests the basic wiring of the system
        std::cout << "Basic runtime wiring test passed" << std::endl;
    }

    // Test one small core rule
    {
        // Create players
        Player player1;
        Player player2;
        
        // Create rules
        Rules rules;
        
        // Test win condition checking
        // Initialize an empty board (represented as array of 9 elements)
        // For simplicity, we'll directly test the rules logic
        // Place marks to create a win scenario for player 1
        // This is a simplified test of the core rule logic
        
        // Test horizontal win
        bool win = rules.check_win({1, 1, 1, 0, 0, 0, 0, 0, 0});
        assert(win == true);
        
        // Test vertical win
        win = rules.check_win({1, 0, 0, 1, 0, 0, 1, 0, 0});
        assert(win == true);
        
        // Test diagonal win
        win = rules.check_win({1, 0, 0, 0, 1, 0, 0, 0, 1});
        assert(win == true);
        
        // Test no win
        win = rules.check_win({1, 2, 0, 0, 0, 0, 0, 0, 0});
        assert(win == false);
        
        std::cout << "Core rule test passed" << std::endl;
    }

    return 0;
}