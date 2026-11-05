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
    
    // Check if the projectile collides with the target tank
    bool collision_detected = projectile->check_collision(target_tank);
    
    // Expect collision to be detected
    assert(collision_detected && "Projectile collision not detected correctly");
    
    // Test no collision when far away
    Tank distant_tank(100, 100);
    bool no_collision = projectile->check_collision(distant_tank);
    
    // Expect no collision
    assert(!no_collision && "Unexpected collision detected");
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    // Run the basic runtime wiring test
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    // Run the core rule test
    test_projectile_collision();
    std::cout << "✓ Projectile collision test passed\n";
    
    std::cout << "All tests passed!\n";
    return 0;
}