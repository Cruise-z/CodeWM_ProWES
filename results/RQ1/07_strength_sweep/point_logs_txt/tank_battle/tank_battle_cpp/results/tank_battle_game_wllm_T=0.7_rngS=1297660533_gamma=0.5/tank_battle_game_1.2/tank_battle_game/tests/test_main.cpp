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
void test_tank_movement_and_firing() {
    Tank tank;
    
    // Test initial position
    assert(tank.get_x() == 0.0f);
    assert(tank.get_y() == 0.0f);
    
    // Test movement
    tank.move(10.0f, 20.0f);
    assert(tank.get_x() == 10.0f);
    assert(tank.get_y() == 20.0f);
    
    // Test firing - should create a projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
    
    std::cout << "Tank movement and firing test passed" << std::endl;
}

// Test one small core rule: Projectile movement and collision
void test_projectile_movement_and_collision() {
    Projectile projectile(0.0f, 0.0f, 1.0f, 1.0f);
    
    // Test initial position
    assert(projectile.get_x() == 0.0f);
    assert(projectile.get_y() == 0.0f);
    
    // Test movement
    projectile.move();
    assert(projectile.get_x() == 1.0f);
    assert(projectile.get_y() == 1.0f);
    
    // Test collision detection with a target at the same position
    bool hit = projectile.check_collision(1.0f, 1.0f, 0.5f);
    assert(hit == true);
    
    // Test collision detection with a target at different position
    hit = projectile.check_collision(0.0f, 0.0f, 0.5f);
    assert(hit == false);
    
    std::cout << "Projectile movement and collision test passed" << std::endl;
}

// Test one small core rule: Scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update(100);
    assert(score.get_score() == 100);
    
    score.update(50);
    assert(score.get_score() == 150);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    try {
        std::cout << "Starting protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        test_tank_movement_and_firing();
        test_projectile_movement_and_collision();
        test_scoring_system();
        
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