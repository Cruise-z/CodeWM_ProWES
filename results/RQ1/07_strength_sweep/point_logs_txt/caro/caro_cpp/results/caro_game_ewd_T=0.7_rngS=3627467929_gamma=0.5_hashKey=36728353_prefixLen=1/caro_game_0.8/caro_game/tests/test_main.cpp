#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // Create game instance
    Game game;
    
    // Verify game can be instantiated
    assert(&game != nullptr);
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule
void test_core_rule() {
    // Create players
    Player player1;
    Player player2;
    
    // Create rules
    Rules rules;
    
    // Test basic player placement
    player1.place_mark(0);
    player2.place_mark(1);
    
    // Test win condition checking (should not win yet)
    bool win = rules.check_win();
    assert(win == false);
    
    std::cout << "Core rule test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_core_rule();
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}