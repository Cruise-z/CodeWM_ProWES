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
    // Original position (0, 0), velocity (1, 1) -> new position (1, 1)
    assert(projectile.get_x() == 1);
    assert(projectile.get_y() == 1);
    
    // Create another projectile to test collision
    Projectile other_projectile(2, 2, 1, 1);
    
    // Test collision detection (should return false initially)
    bool collision = projectile.check_collision(other_projectile);
    assert(collision == false);
    
    // Move the other projectile to collide with the first one
    other_projectile.move(); // Now at (3, 3)
    other_projectile.move(); // Now at (4, 4)
    
    // Test collision again (still no collision)
    collision = projectile.check_collision(other_projectile);
    assert(collision == false);
    
    // Test collision with same position
    Projectile same_position(1, 1, 0, 0);
    collision = projectile.check_collision(same_position);
    assert(collision == true);
}

// Test scoring functionality
void test_scoring_system() {
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score
    score.update(10);
    
    // Score should now be 10
    assert(score.get_score() == 10);
    
    // Update score again
    score.update(5);
    
    // Score should now be 15
    assert(score.get_score() == 15);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        // Test basic runtime wiring
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        // Test projectile movement and collision
        test_projectile_movement_and_collision();
        std::cout << "✓ Projectile movement and collision test passed\n";
        
        // Test scoring system
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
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