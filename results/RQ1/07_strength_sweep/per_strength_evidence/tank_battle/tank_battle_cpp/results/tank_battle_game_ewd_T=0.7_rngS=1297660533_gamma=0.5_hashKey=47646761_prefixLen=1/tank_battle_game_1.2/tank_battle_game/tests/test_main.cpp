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
    
    // Test collision detection
    bool hit = projectile->check_collision(other_tank);
    assert(!hit && "Projectile should not hit tank at (10, 10)");
    
    // Test collision with original tank
    hit = projectile->check_collision(tank);
    assert(hit && "Projectile should hit tank at (0, 0)");
}

// Test score update functionality
void test_score_update() {
    Score score;
    
    // Initially score should be 0
    assert(score.get_points() == 0);
    
    // Update score
    score.update(100);
    assert(score.get_points() == 100);
    
    // Update again
    score.update(50);
    assert(score.get_points() == 150);
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        test_score_update();
        std::cout << "✓ Score update test passed\n";
        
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