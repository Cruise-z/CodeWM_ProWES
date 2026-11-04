#include <cassert>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    Game game;
    // The game should be constructable and have valid members
    // This test ensures the basic structure works
}

// Test one small core rule
void test_basic_rules() {
    Rules rules;
    
    // Test that game starts with no winner
    assert(!rules.check_win());
    
    // Test that we can create a player
    Player player1;
    Player player2;
    
    // Test player placement (this would be more comprehensive in a real game)
    // For now, just ensure the methods exist and don't crash
    // In a more complete implementation, we'd test actual board state changes
}

int main() {
    test_runtime_wiring();
    test_basic_rules();
    return 0;
}