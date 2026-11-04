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
    
    // Verify basic method calls don't throw exceptions
    // These are just sanity checks - actual behavior tested in other tests
    try {
        tank.move();
        tank.fire();
        projectile.move();
        projectile.check_collision();
        score.update();
    } catch (...) {
        assert(false && "Basic method calls should not throw exceptions");
    }
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a projectile at position (0, 0)
    Projectile projectile;
    projectile.setPosition(0, 0);
    
    // Create a tank at position (1, 1)
    Tank tank;
    tank.setPosition(1, 1);
    
    // Initially no collision
    assert(!projectile.checkCollision(tank) && "No collision expected at initial positions");
    
    // Move projectile to same position as tank
    projectile.setPosition(1, 1);
    
    // Now there should be a collision
    assert(projectile.checkCollision(tank) && "Collision expected when positions match");
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initial score should be zero
    assert(score.getScore() == 0 && "Initial score should be zero");
    
    // Update score
    score.update();
    
    // Score should now be 1
    assert(score.getScore() == 1 && "Score should increment to 1 after update");
    
    // Update score again
    score.update();
    
    // Score should now be 2
    assert(score.getScore() == 2 && "Score should increment to 2 after second update");
}

int main() {
    try {
        test_runtime_wiring();
        test_projectile_collision();
        test_scoring_system();
        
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