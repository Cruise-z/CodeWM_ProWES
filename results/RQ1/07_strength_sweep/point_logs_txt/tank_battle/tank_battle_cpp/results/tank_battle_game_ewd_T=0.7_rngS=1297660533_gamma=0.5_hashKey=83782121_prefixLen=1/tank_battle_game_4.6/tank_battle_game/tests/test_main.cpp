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
    assert(projectile.get_x() == 0); // Assuming default x position
    assert(projectile.get_y() == 0); // Assuming default y position
    
    // Test collision detection (should initially return false)
    bool collided = projectile.check_collision();
    assert(collided == false); // No collision with nothing
    
    // Test that we can call all relevant methods without crashing
    projectile.move();
    projectile.check_collision();
}

int main() {
    try {
        // Test basic runtime wiring
        test_runtime_wiring();
        
        // Test one small core rule
        test_projectile_collision();
        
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