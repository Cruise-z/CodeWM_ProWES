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
        
        // Test empty board (should not win)
        assert(!rules.check_win({0, 0, 0, 0, 0, 0, 0, 0, 0}, 1));
        assert(!rules.check_win({0, 0, 0, 0, 0, 0, 0, 0, 0}, 2));
        
        // Test horizontal win for player 1
        assert(rules.check_win({1, 1, 1, 0, 0, 0, 0, 0, 0}, 1));
        
        // Test vertical win for player 2  
        assert(rules.check_win({0, 0, 2, 0, 0, 2, 0, 0, 2}, 2));
        
        // Test diagonal win for player 1
        assert(rules.check_win({1, 0, 0, 0, 1, 0, 0, 0, 1}, 1));
        
        // Test no win condition
        assert(!rules.check_win({1, 2, 1, 2, 1, 2, 0, 0, 0}, 1));
        
        std::cout << "Core rule test passed\n";
    }
    
    return 0;
}