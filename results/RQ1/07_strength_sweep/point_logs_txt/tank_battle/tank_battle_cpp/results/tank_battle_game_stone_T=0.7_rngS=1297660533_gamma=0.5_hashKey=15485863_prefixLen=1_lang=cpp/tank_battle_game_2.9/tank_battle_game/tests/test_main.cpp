#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <memory>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the core components can be instantiated
    // and that the basic game flow can be initiated
    GameEngine engine;
    assert(true); // If we get here, the engine was constructed successfully
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank and a projectile
    Tank tank(100, 100);
    Projectile projectile(100, 100, 0, 0);
    
    // Move the projectile to the same position as the tank
    projectile.move();
    
    // Check for collision
    bool collision = projectile.check_collision(tank);
    
    // Expect collision since they are at the same position
    assert(collision == true);
}

// Test scoring system
void test_scoring_system() {
    Score score;
    assert(score.get_score() == 0);
    
    // Update score
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update again
    score.update(50);
    assert(score.get_score() == 150);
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
    }
}