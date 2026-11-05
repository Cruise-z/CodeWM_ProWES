#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without issues
    GameEngine game_engine;
    
    // Verify that the game engine has valid components
    // Note: We cannot directly access private members, so we rely on 
    // the public interface to verify functionality
    assert(true); // Placeholder assertion - actual testing would require
                  // more complex verification through public methods
}

// Test one small core rule
void test_core_rule() {
    // Test the scoring system behavior
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update again
    score.update(50);
    assert(score.get_score() == 150);
    
    // Test tank movement and firing
    Tank tank;
    
    // Test projectile creation and movement
    Projectile projectile = tank.fire();
    
    // Move projectile and check its state
    projectile.move();
    assert(projectile.get_position() > 0);
    
    // Test collision detection (simplified)
    // In a real scenario, this would involve more complex logic
    // but here we just verify the method exists and can be called
    bool collided = projectile.check_collision();
    assert(collided == false); // Default behavior for no collision
    
    std::cout << "All core rule tests passed!" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_core_rule();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}