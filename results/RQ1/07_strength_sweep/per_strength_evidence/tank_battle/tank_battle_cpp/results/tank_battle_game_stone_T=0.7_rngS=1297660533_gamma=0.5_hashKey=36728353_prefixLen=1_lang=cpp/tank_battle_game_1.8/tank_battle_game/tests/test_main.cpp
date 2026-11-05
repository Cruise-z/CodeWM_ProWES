#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test verifies that the basic components can be instantiated
    // and that the GameEngine can be created without issues
    try {
        GameEngine game_engine;
        assert(true); // If we get here, construction succeeded
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a simple scenario to test projectile collision
    Tank tank(100, 100);
    Projectile projectile(100, 100, 0, 0);
    
    // Move projectile to collide with tank
    projectile.move();
    
    // Check if collision occurred
    bool collision = projectile.check_collision(tank);
    assert(collision && "Projectile should collide with tank at same position");
    
    // Test no collision when far apart
    Projectile projectile2(200, 200, 0, 0);
    bool no_collision = projectile2.check_collision(tank);
    assert(!no_collision && "Projectile should not collide with tank when far apart");
}

// Test scoring system
void test_scoring_system() {
    Score score;
    assert(score.get_score() == 0 && "Initial score should be zero");
    
    // Simulate destroying a tank
    score.update(100);
    assert(score.get_score() == 100 && "Score should increase by 100");
    
    score.update(50);
    assert(score.get_score() == 150 && "Score should accumulate correctly");
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}