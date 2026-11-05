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
    auto initial_pos = tank.get_position();
    assert(initial_pos.x == 0 && initial_pos.y == 0);
    
    // Test movement
    tank.move(10, 20);
    auto new_pos = tank.get_position();
    assert(new_pos.x == 10 && new_pos.y == 20);
    
    // Test firing (should create a projectile)
    auto projectile = tank.fire();
    assert(projectile != nullptr);
    
    std::cout << "Tank behavior test passed" << std::endl;
}

// Test one small core rule: Projectile movement and collision
void test_projectile_behavior() {
    Projectile projectile(5, 5);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 5 && pos.y == 5);
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 5 && pos.y == 6);  // Assuming upward movement
    
    // Test collision detection (should be false initially)
    bool collided = projectile.check_collision(10, 10);
    assert(!collided);
    
    // Test collision detection (should be true when at same position)
    collided = projectile.check_collision(5, 6);
    assert(collided);
    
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
        std::cout << "Starting protocol tests..." << std::endl;
        
        test_runtime_wiring();
        test_tank_behavior();
        test_projectile_behavior();
        test_scoring_system();
        
        std::cout << "All protocol tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}