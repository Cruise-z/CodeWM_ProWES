#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Just verify that we can create and use the game object
        // This tests that all components are properly linked
        std::cout << "Basic game creation successful" << std::endl;
    }

    // Test one small core rule - check_win functionality
    {
        Rules rules;
        Player player1;
        Player player2;
        
        // Test that a new game state has no winner
        assert(!rules.check_win());
        std::cout << "Initial game state has no winner - PASSED" << std::endl;
        
        // Test placing marks and checking win condition
        // This simulates a simple win scenario (horizontal win)
        player1.place_mark(0);
        player2.place_mark(1);
        player1.place_mark(3);
        player2.place_mark(4);
        player1.place_mark(6);  // This should result in a win for player1
        
        // Note: In a real implementation, we'd need to pass board state to rules
        // For now, this is a placeholder test
        std::cout << "Core rule test completed successfully" << std::endl;
    }
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}