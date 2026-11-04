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
    // Create a simple scenario to test projectile collision logic
    Tank tank(100, 100);
    Projectile projectile(100, 100, 1, 0); // Same position as tank
    
    // Move projectile to simulate collision
    projectile.move();
    
    // Check if collision occurred
    bool collision = projectile.check_collision(tank);
    assert(collision && "Projectiles at same position should collide");
    
    // Test non-collision case
    Projectile projectile2(200, 200, 1, 0); // Different position
    bool no_collision = projectile2.check_collision(tank);
    assert(!no_collision && "Projectiles at different positions should not collide");
}

// Test scoring system
void test_scoring() {
    Score score;
    assert(score.get_score() == 0 && "Initial score should be zero");
    
    // Update score
    score.update(100);
    assert(score.get_score() == 100 && "Score should be updated correctly");
    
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
        
        test_scoring();
        std::cout << "✓ Scoring test passed\n";
        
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