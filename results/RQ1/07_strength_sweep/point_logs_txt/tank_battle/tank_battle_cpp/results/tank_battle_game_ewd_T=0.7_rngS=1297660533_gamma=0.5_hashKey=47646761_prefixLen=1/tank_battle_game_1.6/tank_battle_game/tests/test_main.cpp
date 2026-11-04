#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without exceptions
    try {
        GameEngine game_engine;
        assert(true); // If we get here, construction succeeded
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
        assert(false); // Force test failure
    }
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a simple scenario to test collision logic
    Tank tank(100, 100);
    Projectile projectile(100, 100); // Same position as tank
    
    // Test that collision is detected when projectile is at tank's position
    bool collision_detected = projectile.check_collision(tank);
    assert(collision_detected == true);
    
    // Test that no collision is detected when projectile is far from tank
    Projectile projectile_far(200, 200);
    bool no_collision = projectile_far.check_collision(tank);
    assert(no_collision == false);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    test_projectile_collision();
    std::cout << "✓ Projectile collision test passed" << std::endl;
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
}