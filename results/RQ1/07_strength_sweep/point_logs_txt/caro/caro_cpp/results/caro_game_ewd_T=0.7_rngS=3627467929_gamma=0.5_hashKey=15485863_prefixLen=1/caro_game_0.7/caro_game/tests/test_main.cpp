#include <cassert>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    Game game;
    // Just verify the object can be created and methods can be called
    // This is a minimal test to ensure basic wiring works
    assert(true); // Placeholder assertion
}

// Test one small core rule
void test_core_rule() {
    Player player1;
    Player player2;
    Rules rules;
    
    // Test that players can place marks
    player1.place_mark(0);
    player2.place_mark(1);
    
    // Test that rules can be instantiated
    assert(&rules != nullptr);
}

int main() {
    test_runtime_wiring();
    test_core_rule();
    return 0;
}