#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // Verify that we can create a GameEngine instance
    GameEngine game_engine;
    
    // Verify that we can create a Tank instance
    Tank tank;
    
    // Verify that we can create a Projectile instance
    Projectile projectile;
    
    // Verify that we can create a Score instance
    Score score;
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule: Tank movement and firing
void test_tank_behavior() {
    Tank tank;
    
    // Test initial position
    assert(tank.get_x() == 0.0f);
    assert(tank.get_y() == 0.0f);
    
    // Test movement
    tank.move(10.0f, 20.0f);
    assert(tank.get_x() == 10.0f);
    assert(tank.get_y() == 20.0f);
    
    // Test firing creates a projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
    
    std::cout << "Tank behavior test passed" << std::endl;
}

// Test one small core rule: Projectile movement and collision
void test_projectile_behavior() {
    Projectile projectile(0.0f, 0.0f, 1.0f, 0.0f); // Move right
    
    // Test initial position
    assert(projectile.get_x() == 0.0f);
    assert(projectile.get_y() == 0.0f);
    
    // Test movement
    projectile.move();
    assert(projectile.get_x() == 1.0f);
    assert(projectile.get_y() == 0.0f);
    
    // Test collision detection with a target at (2, 0)
    bool hit = projectile.check_collision(2.0f, 0.0f, 0.5f);
    assert(hit == false); // Should not hit yet
    
    // Move projectile closer to target
    projectile.move();
    projectile.move();
    
    // Now it should hit the target
    hit = projectile.check_collision(2.0f, 0.0f, 0.5f);
    assert(hit == true);
    
    std::cout << "Projectile behavior test passed" << std::endl;
}

// Test one small core rule: Scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update(100);
    assert(score.get_score() == 100);
    
    // Test multiple updates
    score.update(50);
    assert(score.get_score() == 150);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_tank_behavior();
        test_projectile_behavior();
        test_scoring_system();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}