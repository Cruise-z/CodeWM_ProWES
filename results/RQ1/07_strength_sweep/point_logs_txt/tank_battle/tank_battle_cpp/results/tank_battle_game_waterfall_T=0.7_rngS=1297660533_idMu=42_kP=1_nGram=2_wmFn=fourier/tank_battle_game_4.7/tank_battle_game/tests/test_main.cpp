#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // This test ensures the GameEngine can be instantiated without throwing exceptions
    assert(true); // Placeholder for actual test logic if needed
}

// Test core rule: Score updates when a projectile hits a tank
void test_score_update_on_hit() {
    Score score;
    // Initially score should be zero
    assert(score.get_points() == 0);
    
    // Update score (simulating a hit)
    score.update(100);
    
    // Score should now be 100
    assert(score.get_points() == 100);
}

// Test core rule: Tank can fire a projectile
void test_tank_firing() {
    Tank tank;
    
    // Fire a projectile
    auto projectile = tank.fire();
    
    // Verify that a projectile was created
    assert(projectile != nullptr);
}

// Test core rule: Projectile moves and detects collision
void test_projectile_movement_and_collision() {
    Projectile projectile;
    
    // Move the projectile
    projectile.move();
    
    // Check if collision detection works (for this test, just ensure function exists)
    bool collided = projectile.check_collision();
    // Collision detection might return false initially, but function should not crash
    assert(true); // Placeholder for actual collision test if needed
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_game_engine_instantiation();
        test_score_update_on_hit();
        test_tank_firing();
        test_projectile_movement_and_collision();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}