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
    projectile->move(); // Move twice to ensure it reaches the tank
    
    // Check if collision occurred - this should trigger score update
    Score score;
    bool collision_detected = projectile->check_collision(score);
    
    // After collision, score should have been updated
    // We're not checking exact score value here, just that update was called
    assert(collision_detected && "Projectile collision should be detected");
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        // Run basic runtime wiring test
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        // Run core rule test
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        std::cout << "All protocol-level tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}