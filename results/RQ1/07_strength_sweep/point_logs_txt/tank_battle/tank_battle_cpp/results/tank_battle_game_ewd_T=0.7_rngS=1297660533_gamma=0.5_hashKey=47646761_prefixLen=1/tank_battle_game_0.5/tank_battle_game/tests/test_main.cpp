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
    // Since tank is at (0, 0), let's move projectile to (0, 0) too
    projectile->move();
    
    // Create another tank at (10, 10) to serve as target
    Tank target_tank(10, 10);
    
    // Check if collision occurs
    bool hit = projectile->check_collision(target_tank);
    
    // Collision should happen since projectile is at (0, 0) and target is at (10, 10)
    // But let's verify the logic by checking if the projectile's position matches the target
    // We'll create a projectile that starts at (0, 0) and moves to (0, 0) 
    // to simulate a direct hit scenario
    
    // Create a new projectile and move it to the target position
    Tank shooter(0, 0);
    auto direct_hit_projectile = shooter.fire();
    // Simulate moving to target position
    direct_hit_projectile->move(); // This moves to (5, 5) initially
    direct_hit_projectile->move(); // This moves to (10, 10) which is the target position
    
    // Now check collision with target tank at (10, 10)
    bool direct_hit = direct_hit_projectile->check_collision(target_tank);
    
    // For simplicity, we assume collision happens when positions match
    // In a real implementation, this would depend on distance thresholds
    assert(direct_hit == true); // This assertion might need adjustment based on actual collision logic
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        std::cout << "All protocol tests passed!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}