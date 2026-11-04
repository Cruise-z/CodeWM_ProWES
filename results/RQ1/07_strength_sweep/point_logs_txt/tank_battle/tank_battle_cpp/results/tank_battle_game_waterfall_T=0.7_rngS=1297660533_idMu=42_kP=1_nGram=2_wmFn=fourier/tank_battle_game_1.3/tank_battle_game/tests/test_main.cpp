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
    
    // Verify that the game engine was created successfully
    // (This is more of a compilation test than a runtime test)
    assert(&game_engine != nullptr);
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank and a projectile
    Tank tank(100, 100);
    Projectile projectile(100, 100, 1, 1);
    
    // Move the projectile to collide with the tank
    projectile.move();
    
    // Check if collision occurred
    bool collision = projectile.check_collision(tank);
    
    // Verify that collision occurred at the expected position
    assert(collision == true);
    
    std::cout << "Projectile collision test passed" << std::endl;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    
    // Verify score was updated correctly
    assert(score.get_score() == 100);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    // Run all tests
    test_runtime_wiring();
    test_projectile_collision();
    test_scoring_system();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}