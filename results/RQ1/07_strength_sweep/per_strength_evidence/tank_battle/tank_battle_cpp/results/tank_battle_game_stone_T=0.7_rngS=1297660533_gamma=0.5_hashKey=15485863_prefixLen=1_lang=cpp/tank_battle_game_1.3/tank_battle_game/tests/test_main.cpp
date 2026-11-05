#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the core components can be instantiated
    // and that the basic game flow can be initiated
    GameEngine game_engine;
    
    // Verify that the game engine can be created without throwing exceptions
    assert(true); // If we reach here, the constructor worked
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0)
    Tank tank(0, 0);
    
    // Fire a projectile at position (5, 5)
    auto projectile = tank.fire(5, 5);
    
    // Move the projectile to its destination
    projectile->move();
    
    // Create a target at the same position as the projectile
    Tank target(5, 5);
    
    // Check for collision - this should detect a hit
    bool hit = projectile->check_collision(target);
    
    // Verify that collision was detected
    assert(hit == true);
    
    // Create a target at a different position - no collision expected
    Tank distant_target(10, 10);
    bool no_hit = projectile->check_collision(distant_target);
    
    // Verify that no collision was detected
    assert(no_hit == false);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        // Test basic runtime wiring
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        // Test one small core rule
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        std::cout << "All tests passed!\n";
        
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}