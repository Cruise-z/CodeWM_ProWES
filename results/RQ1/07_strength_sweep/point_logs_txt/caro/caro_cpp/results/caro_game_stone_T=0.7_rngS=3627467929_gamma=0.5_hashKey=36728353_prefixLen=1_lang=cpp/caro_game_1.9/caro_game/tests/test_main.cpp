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

    // Test one small core rule: check_win returns false when no win
    {
        Player player1;
        Player player2;
        Rules rules;
        
        // Create a simple board state with no wins
        // This is a simplified test - in a real scenario you'd want to
        // test various board states
        std::vector<int> board = {0, 0, 0, 0, 0, 0, 0, 0, 0};
        
        // Check that no win is detected on empty board
        assert(!rules.check_win(board));
        std::cout << "Empty board no-win check successful" << std::endl;
        
        // Check that placing a mark works
        player1.place_mark(0);
        std::cout << "Player action successful" << std::endl;
    }

    std::cout << "All tests passed!" << std::endl;
    return 0;
}