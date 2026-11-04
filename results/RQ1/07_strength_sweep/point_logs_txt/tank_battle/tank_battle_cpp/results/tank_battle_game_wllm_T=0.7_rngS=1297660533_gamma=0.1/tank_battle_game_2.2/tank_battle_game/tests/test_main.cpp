#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
    // Test that we can create a GameEngine instance
    GameEngine game_engine;
    
    // Test that we can create a Tank instance
    Tank tank;
    
    // Test that we can create a Projectile instance
    Projectile projectile;
    
    // Test that we can create a Score instance
    Score score;
    
    // Verify that the objects can be instantiated without throwing exceptions
    assert(true); // If we reach here, instantiation was successful
}

// Test one small core rule: projectile movement and collision detection
void test_projectile_movement_and_collision() {
    // Create a projectile at position (0, 0) with velocity (1, 1)
    Projectile projectile(0, 0, 1, 1);
    
    // Move the projectile once
    projectile.move();
    
    // Check that the projectile has moved correctly
    // Initial position (0, 0), velocity (1, 1) -> new position (1, 1)
    assert(projectile.get_x() == 1);
    assert(projectile.get_y() == 1);
    
    // Create another projectile to test collision
    Projectile other_projectile(1, 1, 0, 0);
    
    // Test collision detection - they should collide at position (1, 1)
    bool collision = projectile.check_collision(other_projectile);
    assert(collision == true);
    
    // Test no collision when far apart
    Projectile distant_projectile(10, 10, 0, 0);
    collision = projectile.check_collision(distant_projectile);
    assert(collision == false);
}

// Test scoring functionality
void test_scoring_system() {
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score by destroying one tank
    score.update(1);
    
    // Score should now be 100 (assuming 100 points per tank)
    assert(score.get_score() == 100);
    
    // Update score again
    score.update(1);
    
    // Score should now be 200
    assert(score.get_score() == 200);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed" << std::endl;
        
        // Test projectile movement and collision
        test_projectile_movement_and_collision();
        std::cout << "✓ Projectile movement and collision test passed" << std::endl;
        
        // Test scoring system
        test_scoring_system();
        std::cout << "✓ Scoring system test passed" << std::endl;
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}