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
    
    // Test simple win condition (this would need actual board state in a real implementation)
    // For now we just verify the method exists and can be called
}

int main() {
    test_runtime_wiring();
    test_basic_rules();
    return 0;
}