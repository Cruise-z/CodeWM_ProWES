#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // Verify that we can create a GameEngine instance
    GameEngine engine;
    
    // Verify that we can create a Tank instance
    Tank tank;
    
    // Verify that we can create a Projectile instance
    Projectile projectile;
    
    // Verify that we can create a Score instance
    Score score;
    
    std::cout << "Basic runtime wiring test passed!" << std::endl;
}

// Test one small core rule: projectile movement and collision
void test_projectile_movement_and_collision() {
    // Create a projectile at position (0, 0) with velocity (1, 1)
    Projectile projectile(0, 0, 1, 1);
    
    // Move the projectile once
    projectile.move();
    
    // Check that the projectile has moved correctly
    assert(projectile.x() == 1);
    assert(projectile.y() == 1);
    
    // Create another projectile at position (5, 5) with velocity (-1, -1)
    Projectile projectile2(5, 5, -1, -1);
    
    // Move the projectile multiple times
    for (int i = 0; i < 3; ++i) {
        projectile2.move();
    }
    
    // Check that the projectile has moved correctly
    assert(projectile2.x() == 2);
    assert(projectile2.y() == 2);
    
    // Test collision detection (should initially return false)
    bool collided = projectile2.check_collision(2, 2);
    assert(collided == true);  // Should collide at position (2, 2)
    
    std::cout << "Projectile movement and collision test passed!" << std::endl;
}

// Test tank firing behavior
void test_tank_firing() {
    Tank tank(10, 10);
    
    // Fire a projectile from the tank
    auto projectile = tank.fire();
    
    // Check that the projectile was created with correct initial position
    assert(projectile.x() == 10);
    assert(projectile.y() == 10);
    
    // Move the projectile and verify its movement
    projectile.move();
    assert(projectile.x() == 11);
    assert(projectile.y() == 11);
    
    std::cout << "Tank firing test passed!" << std::endl;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initial score should be 0
    assert(score.get_score() == 0);
    
    // Update score by destroying 3 tanks
    score.update(3);
    
    // Final score should be 300 (3 tanks * 100 points each)
    assert(score.get_score() == 300);
    
    std::cout << "Scoring system test passed!" << std::endl;
}

int main() {
    try {
        std::cout << "Starting protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        test_projectile_movement_and_collision();
        test_tank_firing();
        test_scoring_system();
        
        std::cout << "All tests passed successfully!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}