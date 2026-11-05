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
    auto projectile = tank.fire();
    
    // Move the projectile to a position where it should collide
    projectile->set_position(10, 10);
    
    // Create another tank at the collision point
    Tank target_tank;
    target_tank.set_position(10, 10);
    
    // Check collision - this should detect a hit
    bool hit = projectile->check_collision(target_tank);
    assert(hit == true);
    
    // Test no collision when far away
    target_tank.set_position(20, 20);
    hit = projectile->check_collision(target_tank);
    assert(hit == false);
    
    std::cout << "Projectile collision test passed" << std::endl;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update score again
    score.update(50);
    assert(score.get_score() == 150);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    test_projectile_collision();
    test_scoring_system();
    
    std::cout << "All protocol tests passed!" << std::endl;
    return 0;
}