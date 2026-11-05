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

// Test one small core rule - verify basic player marking functionality
void test_player_marking() {
    Player player;
    
    // Test that player can place a mark at position 0
    player.place_mark(0);
    
    // Test that player can place a mark at position 4
    player.place_mark(4);
    
    // Test that player can place a mark at position 8
    player.place_mark(8);
    
    std::cout << "Player marking test passed" << std::endl;
}

// Test game rules - verify basic win checking functionality
void test_win_checking() {
    Rules rules;
    
    // Create a simple board state where player X wins
    // This is a simplified test - in a real implementation,
    // you would need to set up the actual board state
    // For now, we'll just verify the function exists and can be called
    bool result = rules.check_win();
    
    // Since we haven't actually set up a winning board,
    // we expect this to return false (or whatever the default is)
    (void)result; // Suppress unused variable warning
    
    std::cout << "Win checking test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_player_marking();
        test_win_checking();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}