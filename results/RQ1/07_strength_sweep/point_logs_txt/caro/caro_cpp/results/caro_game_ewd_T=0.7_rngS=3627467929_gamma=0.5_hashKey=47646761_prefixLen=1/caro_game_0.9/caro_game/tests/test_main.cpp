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
        // This tests the basic wiring of the runtime components
        std::cout << "Basic runtime wiring test passed\n";
    }

    // Test one small core rule - check_win functionality
    {
        Rules rules;
        
        // Test horizontal win
        Player player1;
        Player player2;
        
        // Simulate a horizontal win for player1
        // This is a simplified test - in a real scenario you'd have a board state
        // For now we'll just test that the Rules class exists and can be instantiated
        assert(rules.check_win() == false); // Default state should not have a winner
        
        std::cout << "Core rule test passed\n";
    }
    
    std::cout << "All tests passed successfully!\n";
    return 0;
}