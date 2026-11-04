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
    
    // Create another tank at position (10, 10) - this should not collide
    Tank other_tank(10, 10);
    
    // Move projectile towards the other tank
    projectile->move();
    projectile->move();
    
    // Check collision - should not collide since they're far apart
    bool collision = projectile->check_collision(other_tank);
    assert(!collision && "Projectiles should not collide when far apart");
    
    // Move projectile closer to the other tank
    projectile->move();
    projectile->move();
    projectile->move();
    projectile->move();
    
    // Now check collision again - should collide
    collision = projectile->check_collision(other_tank);
    assert(collision && "Projectiles should collide when close enough");
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed" << std::endl;
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed" << std::endl;
        
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}