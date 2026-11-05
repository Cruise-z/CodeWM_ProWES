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
        // without throwing exceptions
        try {
            game.start_game();
            game.end_game();
        } catch (...) {
            std::cerr << "Runtime wiring test failed\n";
            return 1;
        }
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
        bool win_result = rules.check_win(player1.get_marks(), player2.get_marks());
        assert(win_result == true && "Horizontal win not detected correctly");

        // Test vertical win
        Player player3;
        Player player4;
        player3.place_mark(0);
        player3.place_mark(3);
        player3.place_mark(6);
        
        win_result = rules.check_win(player3.get_marks(), player4.get_marks());
        assert(win_result == true && "Vertical win not detected correctly");

        // Test diagonal win
        Player player5;
        Player player6;
        player5.place_mark(0);
        player5.place_mark(4);
        player5.place_mark(8);
        
        win_result = rules.check_win(player5.get_marks(), player6.get_marks());
        assert(win_result == true && "Diagonal win not detected correctly");

        // Test no win condition
        Player player7;
        Player player8;
        player7.place_mark(0);
        player7.place_mark(2);
        player7.place_mark(4);
        
        win_result = rules.check_win(player7.get_marks(), player8.get_marks());
        assert(win_result == false && "False positive win detected");
    }

    std::cout << "All tests passed!\n";
    return 0;
}