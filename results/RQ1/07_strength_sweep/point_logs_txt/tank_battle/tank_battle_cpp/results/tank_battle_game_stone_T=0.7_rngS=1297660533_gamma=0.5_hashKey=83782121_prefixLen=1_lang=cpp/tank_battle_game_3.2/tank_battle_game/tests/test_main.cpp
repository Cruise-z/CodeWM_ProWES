#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <memory>

// Test basic runtime wiring
void test_game_engine_initialization() {
    GameEngine engine;
    // If we get here without exception, initialization is successful
    assert(true);
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0)
    Tank tank(0, 0);
    
    // Fire a projectile at position (10, 10)
    auto projectile = tank.fire(10, 10);
    
    // Create another tank at position (10, 10) - this should be hit
    Tank target_tank(10, 10);
    
    // Check if projectile collides with target tank
    bool collision = projectile->check_collision(target_tank);
    
    // Should detect collision since they're at the same position
    assert(collision == true);
    
    // Test with non-colliding tank
    Tank other_tank(20, 20);
    bool no_collision = projectile->check_collision(other_tank);
    
    // Should not collide since they're at different positions
    assert(no_collision == false);
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0);
    
    // Update score after destroying a tank
    score.update(100);  // Destroying one tank worth 100 points
    
    // Score should now be 100
    assert(score.get_score() == 100);
    
    // Update score again
    score.update(50);   // Destroying another tank worth 50 points
    
    // Score should now be 150
    assert(score.get_score() == 150);
}

int main() {
    try {
        test_game_engine_initialization();
        test_projectile_collision();
        test_scoring_system();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}