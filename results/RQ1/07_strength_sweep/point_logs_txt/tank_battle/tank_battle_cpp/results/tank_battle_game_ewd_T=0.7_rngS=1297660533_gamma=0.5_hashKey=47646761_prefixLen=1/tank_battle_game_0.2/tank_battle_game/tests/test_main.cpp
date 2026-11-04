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
    
    // Create another tank at a different position to avoid false positives
    Tank other_tank(10, 10);
    
    // Check collision - should detect collision with original tank
    bool collision_detected = projectile->check_collision(tank);
    
    // Collision should be detected since projectile is at same position as tank
    assert(collision_detected && "Projectile collision with tank not detected");
    
    // Test that no collision occurs with other tank
    bool no_collision_with_other = projectile->check_collision(other_tank);
    assert(!no_collision_with_other && "Collision incorrectly detected with other tank");
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0 && "Initial score should be zero");
    
    // Update score
    score.update(100);
    
    // Score should now be 100
    assert(score.get_score() == 100 && "Score not updated correctly");
    
    // Update again
    score.update(50);
    
    // Score should now be 150
    assert(score.get_score() == 150 && "Score not accumulated correctly");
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
        
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}