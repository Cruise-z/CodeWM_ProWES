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
    
    // Create another tank at position (5, 5) to simulate collision
    Tank target_tank(5, 5);
    
    // Check collision - this should detect a hit
    bool hit = projectile->check_collision(target_tank);
    assert(hit && "Projectile should have hit the target tank");
    
    // Test that score is updated when collision occurs
    Score score;
    score.update();
    assert(score.get_score() == 100 && "Score should be incremented by 100");
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        std::cout << "All protocol tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}