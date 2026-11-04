#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test verifies that the basic structure works
    // We just ensure we can create the objects without crashing
    GameEngine engine;
    Tank tank;
    Projectile projectile;
    Score score;
    
    // Basic functionality check
    assert(true); // Placeholder assertion
}

// Test one small core rule
void test_core_rule() {
    // Test that the scoring system works correctly
    Score score;
    
    // Initial score should be 0
    assert(score.get_score() == 0);
    
    // After updating, score should be 100
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update again, score should be 200
    score.update(100);
    assert(score.get_score() == 200);
    
    // Test negative scores (if allowed by design)
    score.update(-50);
    assert(score.get_score() == 150);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        std::cout << "Runtime wiring test passed." << std::endl;
        
        test_core_rule();
        std::cout << "Core rule test passed." << std::endl;
        
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}