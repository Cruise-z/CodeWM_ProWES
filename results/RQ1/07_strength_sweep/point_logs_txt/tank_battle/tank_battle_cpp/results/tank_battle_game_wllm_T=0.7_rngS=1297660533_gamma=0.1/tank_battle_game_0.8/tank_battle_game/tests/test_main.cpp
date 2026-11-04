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
    
    // Move projectile to position (5, 5)
    projectile->move();
    projectile->move();
    
    // Check collision - should not collide since distance > collision radius
    bool collided = projectile->check_collision(other_tank);
    assert(!collided && "Projectiles should not collide when far apart");
    
    // Move projectile closer to the other tank
    projectile->move();
    projectile->move();
    
    // Check collision again - should now collide
    collided = projectile->check_collision(other_tank);
    assert(collided && "Projectiles should collide when close enough");
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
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