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
    
    std::cout << "Runtime wiring tests passed" << std::endl;
}

// Test one small core rule: Tank movement
void test_tank_movement() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    tank.move(10.0f, 10.0f);
    pos = tank.get_position();
    assert(pos.x == 10.0f && pos.y == 10.0f);
    
    std::cout << "Tank movement tests passed" << std::endl;
}

// Test one small core rule: Projectile movement and collision
void test_projectile_movement_and_collision() {
    Projectile projectile(0.0f, 0.0f);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 0.0f && pos.y == 1.0f); // Assuming upward movement
    
    // Test collision detection (no collision initially)
    bool collided = projectile.check_collision(10.0f, 10.0f);
    assert(!collided);
    
    // Test collision detection (with collision)
    collided = projectile.check_collision(0.0f, 1.0f);
    assert(collided);
    
    std::cout << "Projectile movement and collision tests passed" << std::endl;
}

// Test one small core rule: Scoring
void test_scoring() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test score update
    score.update(100);
    assert(score.get_score() == 100);
    
    score.update(50);
    assert(score.get_score() == 150);
    
    std::cout << "Scoring tests passed" << std::endl;
}

int main() {
    try {
        std::cout << "Starting protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        test_tank_movement();
        test_projectile_movement_and_collision();
        test_scoring();
        
        std::cout << "All protocol-level tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}