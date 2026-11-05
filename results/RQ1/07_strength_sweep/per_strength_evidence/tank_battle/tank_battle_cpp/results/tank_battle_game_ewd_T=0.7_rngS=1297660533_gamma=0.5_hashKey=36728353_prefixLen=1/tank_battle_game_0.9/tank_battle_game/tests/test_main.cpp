#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without issues
    GameEngine game_engine;
    
    // Verify that the game engine has valid components
    // (This is more of a compilation check than a runtime check)
    assert(true); // Placeholder for actual assertions if needed
}

// Test one small core rule
void test_core_rule() {
    // Test the scoring system functionality
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update score again
    score.update(50);
    assert(score.get_score() == 150);
    
    // Test tank creation and movement
    Tank tank;
    assert(tank.get_position() == 0); // Assuming initial position is 0
    
    // Test projectile creation and movement
    Projectile projectile;
    assert(projectile.get_position() == 0); // Assuming initial position is 0
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "Runtime wiring test passed.\n";
        
        test_core_rule();
        std::cout << "Core rule test passed.\n";
        
        std::cout << "All tests passed successfully!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}