#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that we can instantiate the GameEngine
    // and that it can be called without throwing exceptions
    try {
        GameEngine game_engine;
        // Just verify we can create it - don't call run() to avoid 
        // side effects in test environment
        assert(true); // If we got here, construction succeeded
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: Tank movement and firing
void test_tank_functionality() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    tank.move(10.0f, 10.0f);
    pos = tank.get_position();
    assert(pos.x == 10.0f && pos.y == 10.0f);
    
    // Test firing (should create a projectile)
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test one small core rule: Projectile movement and collision
void test_projectile_functionality() {
    Projectile projectile(0.0f, 0.0f, 1.0f, 1.0f);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 1.0f && pos.y == 1.0f);
    
    // Test collision detection with same position
    Tank target_tank;
    target_tank.move(1.0f, 1.0f);
    bool collided = projectile.check_collision(target_tank);
    assert(collided == true);
    
    // Test collision detection with different position
    target_tank.move(5.0f, 5.0f);
    collided = projectile.check_collision(target_tank);
    assert(collided == false);
}

// Test one small core rule: Scoring system
void test_score_functionality() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update();
    assert(score.get_score() == 1);
    
    score.update();
    assert(score.get_score() == 2);
}

int main() {
    try {
        std::cout << "Running protocol tests..." << std::endl;
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed" << std::endl;
        
        test_tank_functionality();
        std::cout << "✓ Tank functionality test passed" << std::endl;
        
        test_projectile_functionality();
        std::cout << "✓ Projectile functionality test passed" << std::endl;
        
        test_score_functionality();
        std::cout << "✓ Score functionality test passed" << std::endl;
        
        std::cout << "All protocol tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}