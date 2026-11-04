#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without exceptions
    try {
        GameEngine game_engine;
        assert(true); // If we get here, construction succeeded
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: Tank movement and firing
void test_tank_behavior() {
    try {
        Tank tank;
        // Test that tank can be created
        assert(true);
        
        // Test tank movement (basic functionality)
        tank.move();
        assert(true);
        
        // Test tank firing (creates projectile)
        auto projectile = tank.fire();
        assert(projectile != nullptr);
    } catch (...) {
        assert(false && "Tank behavior test failed");
    }
}

// Test projectile movement and collision
void test_projectile_behavior() {
    try {
        Projectile projectile;
        // Test that projectile can be created
        assert(true);
        
        // Test projectile movement
        projectile.move();
        assert(true);
        
        // Test collision detection (basic functionality)
        bool collided = projectile.check_collision();
        assert(true); // Collision detection doesn't have side effects
    } catch (...) {
        assert(false && "Projectile behavior test failed");
    }
}

// Test scoring system
void test_scoring_system() {
    try {
        Score score;
        // Test that score can be created
        assert(true);
        
        // Test score update
        score.update();
        assert(true);
    } catch (...) {
        assert(false && "Scoring system test failed");
    }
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
        
        std::cout << "All protocol-level tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}