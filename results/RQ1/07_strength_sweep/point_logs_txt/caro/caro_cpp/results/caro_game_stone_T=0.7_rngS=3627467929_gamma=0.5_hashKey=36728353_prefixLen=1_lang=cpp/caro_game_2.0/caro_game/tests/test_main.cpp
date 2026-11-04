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
        // This is a simplified test - in a real scenario, 
        // you'd want to set up a board state properly
        // For now, we're just testing that the check_win function exists and can be called
        
        // Since the actual board state isn't accessible from the interface,
        // we'll just ensure the function exists and returns a boolean
        bool result = rules.check_win(); // Should return false for empty board
        
        assert(result == false);
        std::cout << "Check win function works correctly for empty board" << std::endl;
    }

    std::cout << "All tests passed!" << std::endl;
    return 0;
}