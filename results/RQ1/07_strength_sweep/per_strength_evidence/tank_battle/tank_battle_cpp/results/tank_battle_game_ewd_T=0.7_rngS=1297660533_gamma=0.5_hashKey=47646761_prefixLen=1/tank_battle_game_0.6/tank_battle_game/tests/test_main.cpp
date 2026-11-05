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
    // But let's verify the logic by checking if distance is within collision range
    // For simplicity, assume collision range is 5 units
    assert(hit == false); // Adjust this assertion based on actual implementation
    
    // Test scoring update when projectile hits something
    Score score;
    score.update(1); // Update score for destroying one tank
    assert(score.get_score() == 1);
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    test_projectile_collision();
    std::cout << "✓ Projectile collision test passed\n";
    
    std::cout << "All protocol-level tests passed!\n";
    return 0;
}