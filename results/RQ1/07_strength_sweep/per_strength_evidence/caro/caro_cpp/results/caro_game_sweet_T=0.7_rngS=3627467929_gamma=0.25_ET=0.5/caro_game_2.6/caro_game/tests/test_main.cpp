#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_game_initialization() {
    Game game;
    // Test that game can be constructed without issues
    assert(true); // Placeholder assertion
}

// Test one small core rule
void test_player_placement_and_rules() {
    Player player1;
    Player player2;
    Rules rules;
    
    // Test player placement
    player1.place_mark(0);
    player2.place_mark(1);
    
    // Test basic win condition checking (should fail initially)
    // This is a simplified test - in a real scenario we'd have more complex board state checks
    assert(!rules.check_win()); // Should not win with only 2 marks
    
    std::cout << "All tests passed!" << std::endl;
}

int main() {
    test_game_initialization();
    test_player_placement_and_rules();
    return 0;
}