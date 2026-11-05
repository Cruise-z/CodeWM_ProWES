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

// Test one small core rule - Score update functionality
void test_score_update() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0);
    
    // Update score
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update again
    score.update(50);
    assert(score.get_score() == 150);
    
    // Update with negative value
    score.update(-25);
    assert(score.get_score() == 125);
}

// Test Tank movement functionality
void test_tank_movement() {
    Tank tank;
    
    // Verify initial position
    auto pos = tank.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Move tank
    tank.move(10.0f, 20.0f);
    pos = tank.get_position();
    assert(pos.x == 10.0f && pos.y == 20.0f);
}

// Test Projectile creation and movement
void test_projectile_movement() {
    Projectile proj(0.0f, 0.0f, 1.0f, 1.0f);
    
    // Verify initial position
    auto pos = proj.get_position();
    assert(pos.x == 0.0f && pos.y == 0.0f);
    
    // Move projectile
    proj.move();
    pos = proj.get_position();
    assert(pos.x == 1.0f && pos.y == 1.0f);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    test_score_update();
    std::cout << "✓ Score update test passed" << std::endl;
    
    test_tank_movement();
    std::cout << "✓ Tank movement test passed" << std::endl;
    
    test_projectile_movement();
    std::cout << "✓ Projectile movement test passed" << std::endl;
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
}