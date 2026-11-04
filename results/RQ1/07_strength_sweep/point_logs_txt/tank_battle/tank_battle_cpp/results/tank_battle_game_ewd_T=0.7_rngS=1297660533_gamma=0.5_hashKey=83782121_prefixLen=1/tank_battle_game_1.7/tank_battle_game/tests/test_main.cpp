#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <memory>

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
    // Test that we can create a GameEngine instance
    GameEngine game_engine;
    
    // Test that we can create a Tank instance
    Tank tank;
    
    // Test that we can create a Projectile instance
    Projectile projectile;
    
    // Test that we can create a Score instance
    Score score;
    
    // Verify basic method calls don't throw
    tank.move();
    tank.fire();
    projectile.move();
    projectile.check_collision();
    score.update();
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a projectile at position (0, 0)
    Projectile projectile;
    projectile.move(); // Move once to set initial state
    
    // Test that projectile can check collision (should not crash)
    bool collided = projectile.check_collision();
    assert(collided == false); // Default behavior - no collision
    
    // Test that score updates when projectile reports collision
    Score score;
    score.update();
}

int main() {
    try {
        test_runtime_wiring();
        test_projectile_collision();
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}