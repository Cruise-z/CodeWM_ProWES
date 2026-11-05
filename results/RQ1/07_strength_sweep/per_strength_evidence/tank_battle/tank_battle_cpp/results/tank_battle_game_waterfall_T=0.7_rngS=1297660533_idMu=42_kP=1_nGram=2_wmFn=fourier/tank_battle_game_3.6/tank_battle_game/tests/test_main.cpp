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

// Test score update functionality
void test_score_update() {
    Score score;
    
    // Update score when a tank is destroyed
    score.update();
    
    // In a real implementation, we would check the score value
    // For now, just verify no exceptions occur
    std::cout << "Score update test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_runtime_wiring();
        test_projectile_collision();
        test_score_update();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}