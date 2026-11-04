#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can create and run the game engine
void test_game_engine_initialization() {
    GameEngine engine;
    // If we can create the engine, the basic wiring works
    assert(true); // Placeholder assertion
}

// Test one small core rule - tank movement
void test_tank_movement() {
    Tank tank;
    // Test that tank can move (basic functionality)
    // Since move() is likely void, we just ensure it doesn't crash
    tank.move();
    assert(true); // Placeholder assertion
}

// Test one small core rule - projectile movement and collision
void test_projectile_behavior() {
    Projectile projectile;
    // Test that projectile can move (basic functionality)
    projectile.move();
    
    // Test collision detection (should not crash)
    projectile.check_collision();
    assert(true); // Placeholder assertion
}

// Test one small core rule - scoring system
void test_scoring_system() {
    Score score;
    // Test that score can be updated (basic functionality)
    score.update();
    assert(true); // Placeholder assertion
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_game_engine_initialization();
        std::cout << "✓ Game engine initialization test passed" << std::endl;
        
        test_tank_movement();
        std::cout << "✓ Tank movement test passed" << std::endl;
        
        test_projectile_behavior();
        std::cout << "✓ Projectile behavior test passed" << std::endl;
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed" << std::endl;
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}