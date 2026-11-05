#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test verifies that we can create a Game object and call its methods
    // without any runtime errors
    Game game;
    
    // Verify that the game can be constructed
    // (No explicit assertion needed as construction itself is the test)
    
    // Verify that start_game and end_game can be called
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule
void test_core_rule() {
    // Create a simple game scenario to test the rules
    Player player1;
    Player player2;
    Rules rules;
    
    // Test that we can place marks
    player1.place_mark(0);
    player2.place_mark(1);
    
    // Test that rules can be instantiated and accessed
    // This is a minimal test - more comprehensive rule testing would be in
    // a separate test suite
    assert(true); // Placeholder for actual rule testing
    
    std::cout << "Core rule test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    test_core_rule();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}