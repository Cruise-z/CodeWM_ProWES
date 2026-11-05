#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // This test ensures the GameEngine can be instantiated without throwing exceptions
    assert(true); // Placeholder for actual functionality
}

// Test core rule: Tank movement and firing
void test_tank_behavior() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    tank.move(1.0f, 1.0f);
    pos = tank.get_position();
    assert(pos.x == 1.0f && pos.y == 1.0f);
    
    // Test firing (should create a projectile)
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test core rule: Projectile movement and collision detection
void test_projectile_behavior() {
    Projectile projectile(0.0f, 0.0f, 1.0f, 0.0f); // Move right
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 1.0f && pos.y == 0.0f);
    
    // Test collision with tank (should not collide initially)
    Tank tank;
    bool collided = projectile.check_collision(tank);
    assert(!collided);
}

// Test core rule: Scoring system
void test_score_behavior() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update(100);
    assert(score.get_score() == 100);
    
    // Test multiple updates
    score.update(50);
    assert(score.get_score() == 150);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_game_engine_instantiation();
        test_tank_behavior();
        test_projectile_behavior();
        test_score_behavior();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}