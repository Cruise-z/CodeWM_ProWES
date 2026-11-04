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
    
    // Move projectile to a position where it should collide with tank
    // Since tank is at (0, 0), let's move projectile to (0, 0) as well
    projectile->move();
    
    // Check collision - this should detect a collision since both are at origin
    bool collision = projectile->check_collision(0, 0);
    assert(collision && "Projectile should collide with tank at origin");
    
    // Test that no collision occurs when positions don't match
    collision = projectile->check_collision(1, 1);
    assert(!collision && "Projectile should not collide with tank at different position");
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    try {
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        std::cout << "All protocol-level tests passed!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}