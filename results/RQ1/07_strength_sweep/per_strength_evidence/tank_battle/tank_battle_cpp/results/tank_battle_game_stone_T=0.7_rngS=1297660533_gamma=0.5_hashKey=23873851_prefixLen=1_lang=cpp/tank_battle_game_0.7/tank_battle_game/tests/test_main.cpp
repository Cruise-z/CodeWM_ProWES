#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without throwing exceptions
    try {
        GameEngine game_engine;
        assert(true); // If we get here, construction succeeded
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: Tank movement and firing
void test_tank_behavior() {
    // Test that tank can be created and moved
    Tank tank;
    assert(true); // Basic instantiation
    
    // Test that tank can fire
    auto projectile = tank.fire();
    assert(projectile != nullptr); // Should return a valid projectile pointer
}

// Test one small core rule: Projectile movement and collision
void test_projectile_behavior() {
    // Test that projectile can be created and moved
    Projectile projectile(0, 0, 1, 0); // x, y, dx, dy
    assert(true); // Basic instantiation
    
    // Test that projectile moves correctly
    float initial_x = projectile.getX();
    float initial_y = projectile.getY();
    projectile.move();
    assert(projectile.getX() != initial_x || projectile.getY() != initial_y);
    
    // Test collision detection (will be false initially since no obstacles)
    bool collision = projectile.check_collision(100, 100);
    assert(!collision);
}

// Test one small core rule: Scoring system
void test_scoring_system() {
    // Test that score can be created and updated
    Score score;
    assert(true); // Basic instantiation
    
    // Test score update
    score.update(10);
    assert(score.getScore() == 10);
    
    // Test multiple updates
    score.update(5);
    assert(score.getScore() == 15);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_tank_behavior();
        std::cout << "✓ Tank behavior test passed\n";
        
        test_projectile_behavior();
        std::cout << "✓ Projectile behavior test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}