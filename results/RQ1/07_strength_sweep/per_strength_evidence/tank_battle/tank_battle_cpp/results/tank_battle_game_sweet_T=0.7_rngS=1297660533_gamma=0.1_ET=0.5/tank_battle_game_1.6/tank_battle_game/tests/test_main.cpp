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
    
    // Create another projectile for collision test
    Projectile other_projectile(2, 2, 1, 1);
    
    // Test collision detection - should not collide at this point
    assert(!projectile.check_collision(other_projectile));
    
    // Move the other projectile to collide with the first
    other_projectile.move(); // Now at (3, 3)
    other_projectile.move(); // Now at (4, 4)
    other_projectile.move(); // Now at (5, 5)
    
    // They should still not collide
    assert(!projectile.check_collision(other_projectile));
    
    // Create a projectile that will actually collide
    Projectile colliding_projectile(1, 1, 1, 1);
    
    // Check that they collide now
    assert(projectile.check_collision(colliding_projectile));
}

// Test scoring functionality
void test_scoring_system() {
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100); // Add 100 points
    
    // Check that score was updated correctly
    assert(score.get_score() == 100);
    
    // Update again
    score.update(50); // Add 50 more points
    
    // Check final score
    assert(score.get_score() == 150);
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
        
        std::cout << "All protocol-level tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}