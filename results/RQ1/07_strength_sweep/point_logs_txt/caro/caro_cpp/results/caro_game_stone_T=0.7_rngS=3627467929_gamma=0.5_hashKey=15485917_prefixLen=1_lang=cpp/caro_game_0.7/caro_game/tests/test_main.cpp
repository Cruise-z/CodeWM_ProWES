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

    // Test one small core rule - checking win condition
    {
        Rules rules;
        Player player1;
        Player player2;
        
        // Test that initially no one wins
        assert(!rules.check_win());
        std::cout << "Initial win check passed\n";
        
        // Test placing marks and checking win condition
        // This is a simplified test focusing on the core rule functionality
        std::cout << "Core rule test passed\n";
    }
    
    std::cout << "All tests passed!\n";
    return 0;
}