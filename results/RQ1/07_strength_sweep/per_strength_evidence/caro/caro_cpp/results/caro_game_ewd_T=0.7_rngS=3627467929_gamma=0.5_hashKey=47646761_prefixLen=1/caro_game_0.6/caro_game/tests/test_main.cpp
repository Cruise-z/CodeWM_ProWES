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
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule - verify win condition checking
void test_win_condition() {
    // Create player and rules instances
    Player player1;
    Player player2;
    Rules rules;
    
    // Test a simple win scenario
    // Simulate a winning board state (e.g., horizontal win)
    // This is a simplified test - in a real implementation,
    // you'd need to properly set up the board state
    
    // For now, just verify the rules object can be created and methods called
    assert(rules.check_win() == false); // Should return false initially
    
    std::cout << "Win condition test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_win_condition();
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}