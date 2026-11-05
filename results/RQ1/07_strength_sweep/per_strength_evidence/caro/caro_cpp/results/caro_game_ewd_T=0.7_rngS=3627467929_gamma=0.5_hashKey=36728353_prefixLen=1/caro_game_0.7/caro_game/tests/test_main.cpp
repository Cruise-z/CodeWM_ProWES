#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
    // Create game instance
    Game game;
    
    // Verify that we can call start_game and end_game without issues
    game.start_game();
    game.end_game();
    
    std::cout << "Basic runtime wiring test passed" << std::endl;
}

// Test one small core rule - verify player can place marks and rules can detect a win
void test_core_rule() {
    // Create players
    Player player1;
    Player player2;
    
    // Create rules
    Rules rules;
    
    // Create game
    Game game;
    
    // Simulate a simple winning scenario
    // Player 1 places marks at positions 0, 1, 2 (a win for player 1)
    player1.place_mark(0);
    player2.place_mark(4);
    player1.place_mark(1);
    player2.place_mark(3);
    player1.place_mark(2);
    
    // Check if player 1 has won
    assert(rules.check_win() == true);
    
    std::cout << "Core rule test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_core_rule();
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}