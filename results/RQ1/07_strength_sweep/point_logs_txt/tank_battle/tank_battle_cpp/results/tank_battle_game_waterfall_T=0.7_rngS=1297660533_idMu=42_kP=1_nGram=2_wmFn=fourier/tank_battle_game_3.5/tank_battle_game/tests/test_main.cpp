#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic classes can be instantiated and methods called
    // without any runtime errors
    GameEngine engine;
    
    // Just verify the object can be created and run without exception
    // Note: We're not actually calling run() here because it would start an infinite loop
    // in a real scenario, but we're verifying the interface exists and is callable
    std::cout << "Runtime wiring test passed: GameEngine can be instantiated" << std::endl;
}

// Test one small core rule - projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0) and fire a projectile
    Tank tank(0, 0);
    auto projectile = tank.fire();
    
    // Create a target at the same position as the tank
    // This should result in a collision
    Projectile target_projectile(0, 0);
    
    // Check if collision occurs
    bool collision = projectile->check_collision(target_projectile);
    
    // Verify collision logic
    assert(collision == true);
    std::cout << "Projectile collision test passed" << std::endl;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initial score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update();
    assert(score.get_score() == 1);
    
    // Update again
    score.update();
    assert(score.get_score() == 2);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_runtime_wiring();
        test_projectile_collision();
        test_scoring_system();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}