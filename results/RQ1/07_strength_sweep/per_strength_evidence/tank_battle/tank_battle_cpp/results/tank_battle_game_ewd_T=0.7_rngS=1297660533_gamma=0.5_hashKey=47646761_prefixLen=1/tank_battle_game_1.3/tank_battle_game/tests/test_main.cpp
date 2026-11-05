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
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0) and fire a projectile
    Tank tank(0, 0);
    auto projectile = tank.fire();
    
    // Move projectile to position (5, 5)
    projectile->move();
    projectile->move();
    
    // Create another tank at position (5, 5) - this should collide
    Tank target_tank(5, 5);
    
    // Check collision - should detect collision since projectile is at (5, 5)
    bool hit = projectile->check_collision(target_tank);
    
    // Verify that collision was detected
    assert(hit && "Projectile should have hit the target tank");
    
    // Test that no collision occurs when tanks are far apart
    Tank distant_tank(10, 10);
    bool no_hit = projectile->check_collision(distant_tank);
    assert(!no_hit && "Projectile should not have hit the distant tank");
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    try {
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        std::cout << "All tests passed!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}