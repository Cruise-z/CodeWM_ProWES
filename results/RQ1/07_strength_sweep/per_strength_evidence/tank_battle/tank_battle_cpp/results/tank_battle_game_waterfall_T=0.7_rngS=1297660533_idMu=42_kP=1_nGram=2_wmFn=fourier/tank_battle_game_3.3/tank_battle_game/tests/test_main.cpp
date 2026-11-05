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

// Test one small core rule - scoring system
void test_scoring_rule() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test score update
    score.update(100);
    assert(score.get_score() == 100);
    
    // Test multiple updates
    score.update(50);
    assert(score.get_score() == 150);
    
    // Test score reset
    score.reset();
    assert(score.get_score() == 0);
}

// Test tank entity behavior
void test_tank_entity() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    tank.move(10.0f, 20.0f);
    pos = tank.get_position();
    assert(pos.x == 10.0f && pos.y == 20.0f);
    
    // Test firing (should create a projectile)
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test projectile entity behavior
void test_projectile_entity() {
    Projectile projectile(0.0f, 0.0f);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Test movement
    projectile.move(5.0f, 5.0f);
    pos = projectile.get_position();
    assert(pos.x == 5.0f && pos.y == 5.0f);
    
    // Test collision detection with same position
    Tank tank;
    tank.move(5.0f, 5.0f);
    bool collided = projectile.check_collision(tank);
    assert(collided == true);
    
    // Test collision detection with different position
    tank.move(10.0f, 10.0f);
    collided = projectile.check_collision(tank);
    assert(collided == false);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    test_scoring_rule();
    std::cout << "✓ Scoring rule test passed" << std::endl;
    
    test_tank_entity();
    std::cout << "✓ Tank entity test passed" << std::endl;
    
    test_projectile_entity();
    std::cout << "✓ Projectile entity test passed" << std::endl;
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
}