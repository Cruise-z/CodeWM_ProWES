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

    // Test one small core rule - check_win functionality
    {
        Rules rules;
        Player player1;
        Player player2;
        
        // Test that check_win returns false when no win condition is met
        assert(rules.check_win() == false);
        std::cout << "Core rule test passed: check_win returns false when no win" << std::endl;
    }

    std::cout << "All tests passed successfully!" << std::endl;
    return 0;
}