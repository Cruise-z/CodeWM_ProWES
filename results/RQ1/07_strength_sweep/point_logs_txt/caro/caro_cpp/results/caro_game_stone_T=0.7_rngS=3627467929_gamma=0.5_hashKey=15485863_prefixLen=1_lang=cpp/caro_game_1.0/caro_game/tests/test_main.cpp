#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
    // Create game instance
    Game game;
    
    // Verify that we can call start_game and end_game without exceptions
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule - verify basic win condition checking
void test_basic_win_condition() {
    // Create player and rules instances
    Player player1;
    Player player2;
    Rules rules;
    
    // Test empty board (should not have winner)
    assert(!rules.check_win()); // No moves yet, so no win
    
    // Simulate a win scenario: player1 places marks at positions 0, 1, 2
    player1.place_mark(0);
    player1.place_mark(1);
    player1.place_mark(2);
    
    // Check win condition after placing winning marks
    assert(rules.check_win() == true); // Should detect win
    
    std::cout << "Basic win condition test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_basic_win_condition();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}