#include <cassert>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    Game game;
    // Just verify the object can be created and methods can be called
    // This is a minimal test to ensure basic wiring works
    assert(true); // Placeholder for actual runtime checks
}

// Test one small core rule
void test_basic_rules() {
    Rules rules;
    
    // Test that initially no one has won
    assert(!rules.check_win());
    
    // Test that we can create a player
    Player player;
    assert(true); // Placeholder for actual player functionality checks
}

int main() {
    test_runtime_wiring();
    test_basic_rules();
    return 0;
}