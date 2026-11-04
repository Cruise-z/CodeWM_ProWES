#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
    // Create game instance
    Game game;
    
    // Verify that we can start and end the game without crashing
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed!" << std::endl;
}

// Test one small core rule - verify basic win condition checking
void test_basic_win_condition() {
    // Create players and rules
    Player player1;
    Player player2;
    Rules rules;
    
    // Create a simple board state where player1 has three in a row
    // Board positions: 0 1 2
    //                  3 4 5  
    //                  6 7 8
    // Player1 marks positions 0, 1, 2 (top row)
    player1.place_mark(0);
    player1.place_mark(1);
    player1.place_mark(2);
    
    // Check if player1 wins
    bool player1_wins = rules.check_win();
    
    // Reset for next test
    // Player2 marks positions 0, 3, 6 (left column)
    player2.place_mark(0);
    player2.place_mark(3);
    player2.place_mark(6);
    
    // Check if player2 wins
    bool player2_wins = rules.check_win();
    
    // We expect player1 to win in the first case and player2 in the second
    assert(player1_wins == true);
    assert(player2_wins == true);
    
    std::cout << "Basic win condition test passed!" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_basic_win_condition();
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}