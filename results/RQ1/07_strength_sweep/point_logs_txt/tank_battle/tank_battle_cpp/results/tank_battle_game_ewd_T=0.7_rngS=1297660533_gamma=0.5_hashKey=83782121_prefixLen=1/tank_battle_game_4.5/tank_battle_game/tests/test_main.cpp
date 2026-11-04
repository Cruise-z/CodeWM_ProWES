#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <memory>

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
    // Test that we can create a GameEngine instance
    GameEngine engine;
    
    // Test that we can create a Tank instance
    Tank tank;
    
    // Test that we can create a Projectile instance
    Projectile projectile;
    
    // Test that we can create a Score instance
    Score score;
    
    // Verify basic method calls don't crash
    tank.move();
    tank.fire();
    projectile.move();
    projectile.check_collision();
    score.update();
}

// Test one small core rule: Projectile collision detection
void test_projectile_collision() {
    // Create a projectile at position (0, 0)
    Projectile projectile;
    projectile.move(); // Move once to set initial state
    
    // Test that projectile can be created and moved
    assert(projectile.get_position_x() == 0);
    assert(projectile.get_position_y() == 0);
    
    // Test collision detection (should initially be false)
    bool collision = projectile.check_collision();
    assert(collision == false);
}

// Test tank firing and projectile creation
void test_tank_firing() {
    Tank tank;
    
    // Fire a projectile
    auto projectile = tank.fire();
    
    // Verify projectile was created
    assert(projectile != nullptr);
    
    // Verify projectile has correct initial position (same as tank)
    assert(projectile->get_position_x() == 0);
    assert(projectile->get_position_y() == 0);
}

// Test score updates
void test_score_update() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0);
    
    // Update score
    score.update();
    
    // After update, score should be incremented
    assert(score.get_score() == 1);
}

int main() {
    try {
        // Run all tests
        test_runtime_wiring();
        test_projectile_collision();
        test_tank_firing();
        test_score_update();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}