#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the core components can be instantiated
    // and that the basic game flow can be initiated
    GameEngine engine;
    assert(true); // If we get here, the engine was created successfully
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank and a projectile
    Tank tank;
    Projectile projectile;
    
    // Move the tank and projectile to known positions
    tank.move(10, 10);
    projectile.move(10, 10);
    
    // Check if they collide (they should at this position)
    bool collision = projectile.check_collision(tank);
    assert(collision == true);
    
    // Move projectile away
    projectile.move(20, 20);
    collision = projectile.check_collision(tank);
    assert(collision == false);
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
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}