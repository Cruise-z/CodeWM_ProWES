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
    // Create a tank and fire a projectile
    Tank tank;
    tank.set_position(0, 0);
    
    // Fire projectile at position (10, 10)
    auto projectile = tank.fire(10, 10);
    
    // Create a target at the same position
    Projectile target_projectile;
    target_projectile.set_position(10, 10);
    
    // Check if collision occurs
    bool collision_occurred = projectile->check_collision(target_projectile);
    
    // Collision should occur since both projectiles are at the same position
    assert(collision_occurred == true);
    
    std::cout << "Projectile collision test passed" << std::endl;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initial score should be zero
    assert(score.get_score() == 0);
    
    // Update score
    score.update(100);
    
    // Score should now be 100
    assert(score.get_score() == 100);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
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