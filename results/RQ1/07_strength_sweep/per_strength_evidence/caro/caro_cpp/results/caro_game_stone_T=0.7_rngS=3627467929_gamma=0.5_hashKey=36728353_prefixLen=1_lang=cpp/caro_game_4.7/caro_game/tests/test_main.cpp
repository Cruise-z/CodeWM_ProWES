#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // The game object should be constructible
        std::cout << "Basic game construction successful" << std::endl;
    }

    // Test one small core rule - winning condition
    {
        Player player1;
        Player player2;
        Rules rules;
        
        // Test horizontal win
        player1.place_mark(0);
        player1.place_mark(1);
        player1.place_mark(2);
        
        // Check if player1 wins
        assert(rules.check_win(player1.get_marks()) == true);
        std::cout << "Horizontal win check successful" << std::endl;
        
        // Test vertical win
        Player player3;
        player3.place_mark(0);
        player3.place_mark(3);
        player3.place_mark(6);
        
        // Check if player3 wins
        assert(rules.check_win(player3.get_marks()) == true);
        std::cout << "Vertical win check successful" << std::endl;
        
        // Test diagonal win
        Player player4;
        player4.place_mark(0);
        player4.place_mark(4);
        player4.place_mark(8);
        
        // Check if player4 wins
        assert(rules.check_win(player4.get_marks()) == true);
        std::cout << "Diagonal win check successful" << std::endl;
    }
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}