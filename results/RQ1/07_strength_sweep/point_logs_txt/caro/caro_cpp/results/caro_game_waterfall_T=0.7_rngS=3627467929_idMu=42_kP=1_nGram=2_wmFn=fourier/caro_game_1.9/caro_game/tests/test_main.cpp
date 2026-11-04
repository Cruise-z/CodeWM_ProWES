#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic runtime setup works correctly
    // by creating a game instance and calling start and end game methods
    Game game;
    
    // These calls should not throw exceptions and should complete successfully
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule
void test_core_rule() {
    // Test the rules functionality with a simple win condition
    Rules rules;
    Player player1;
    Player player2;
    
    // Place marks to form a winning line (horizontal)
    player1.place_mark(0);
    player1.place_mark(1);
    player1.place_mark(2);
    
    // Check if player1 has won
    bool win_result = rules.check_win(player1.get_marks(), player2.get_marks());
    
    // Assert that player1 wins
    assert(win_result == true);
    
    std::cout << "Core rule test passed\n";
}

int main() {
    std::cout << "Running protocol tests...\n";
    
    test_runtime_wiring();
    test_core_rule();
    
    std::cout << "All tests passed!\n";
    return 0;
}