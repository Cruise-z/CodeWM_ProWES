#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Just verify we can create and use the game object
        // No explicit functionality tested here since it's just wiring
        std::cout << "Basic game object creation successful" << std::endl;
    }

    // Test one small core rule: checkWin when there's no winner
    {
        Player player1;
        Player player2;
        Rules rules;
        
        // Create a board state with no winner
        // We'll simulate this by testing the rules logic directly
        // Since the actual board state isn't exposed in the interface,
        // we're just testing that the check_win method exists and returns false
        // in an initial state (which is what the current design implies)
        
        // The Rules class should have check_win method
        // We test that the function exists and can be called
        bool result = rules.check_win(); // This should return false initially
        
        assert(result == false);
        std::cout << "Core rule test passed: check_win returns false when no win condition" << std::endl;
    }

    std::cout << "All tests passed!" << std::endl;
    return 0;
}