#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without throwing exceptions
    try {
        GameEngine game_engine;
        // If we get here without exception, the wiring is correct
        assert(true);
    } catch (...) {
        assert(false && "Runtime wiring failed");
    }
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0)
    Tank tank(0, 0);
    
    // Fire a projectile at position (10, 10)
    auto projectile = tank.fire(10, 10);
    
    // Create another tank at position (10, 10) - this should collide
    Tank target_tank(10, 10);
    
    // Move the projectile to its destination
    projectile->move();
    
    // Check if collision occurred
    bool hit = projectile->check_collision(target_tank);
    
    // Verify that collision happened
    assert(hit && "Projectile should have hit the target tank");
    
    // Create a tank at a different position (should not collide)
    Tank distant_tank(20, 20);
    
    // Check collision again
    bool no_hit = projectile->check_collision(distant_tank);
    
    // Verify that no collision occurred
    assert(!no_hit && "Projectile should not have hit the distant tank");
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    // Run the runtime wiring test
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    // Run the core rule test
    test_projectile_collision();
    std::cout << "✓ Projectile collision test passed" << std::endl;
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}