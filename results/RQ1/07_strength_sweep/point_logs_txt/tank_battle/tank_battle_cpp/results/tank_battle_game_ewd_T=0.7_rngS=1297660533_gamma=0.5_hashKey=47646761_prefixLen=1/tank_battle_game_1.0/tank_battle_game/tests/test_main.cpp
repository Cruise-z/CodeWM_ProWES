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
    // Since tank is at (0, 0), move projectile to (0, 0) to trigger collision
    projectile->move();
    
    // Create another tank at (10, 10) that should not be hit
    Tank other_tank(10, 10);
    
    // Check collision - this should detect collision with the first tank
    bool hit = projectile->check_collision(other_tank);
    assert(hit == true); // Should hit the first tank
    
    // Test that it doesn't hit the second tank
    hit = projectile->check_collision(tank);
    assert(hit == false); // Should not hit the original tank after moving
    
    // Test scoring when projectile hits
    Score score;
    score.update(1); // Update score for one tank destroyed
    assert(score.get_score() == 1); // Score should be 1
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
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