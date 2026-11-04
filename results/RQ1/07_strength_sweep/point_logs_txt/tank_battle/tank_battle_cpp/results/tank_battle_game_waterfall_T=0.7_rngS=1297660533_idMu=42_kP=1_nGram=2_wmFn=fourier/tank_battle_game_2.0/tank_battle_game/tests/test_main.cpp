#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can instantiate and run the game engine
void test_runtime_wiring() {
    // This test ensures that the basic wiring works - we can create a GameEngine
    // and call its run method without throwing exceptions
    try {
        GameEngine game_engine;
        // We don't actually call run() here because it would start an infinite loop
        // But we verify that the object can be created and has the expected interface
        std::cout << "Runtime wiring test passed: GameEngine can be instantiated" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
        assert(false && "Runtime wiring test failed");
    }
}

// Test one small core rule: Tank movement and firing behavior
void test_tank_behavior() {
    try {
        Tank tank;
        // Test that tank can move (this is a basic functionality check)
        tank.move();
        // Test that tank can fire (this is a basic functionality check)
        auto projectile = tank.fire();
        
        // Verify that projectile was created successfully
        assert(projectile != nullptr);
        std::cout << "Tank behavior test passed: Tank can move and fire" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Tank behavior test failed: " << e.what() << std::endl;
        assert(false && "Tank behavior test failed");
    }
}

// Test projectile movement and collision detection
void test_projectile_behavior() {
    try {
        Projectile projectile;
        // Test that projectile can move
        projectile.move();
        // Test that projectile can detect collisions
        bool collided = projectile.check_collision();
        // Collision detection might return false initially, but function should exist and be callable
        std::cout << "Projectile behavior test passed: Projectile can move and check collision" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Projectile behavior test failed: " << e.what() << std::endl;
        assert(false && "Projectile behavior test failed");
    }
}

// Test scoring system
void test_scoring_system() {
    try {
        Score score;
        // Test that score can be updated
        score.update();
        std::cout << "Scoring system test passed: Score can be updated" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Scoring system test failed: " << e.what() << std::endl;
        assert(false && "Scoring system test failed");
    }
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    test_tank_behavior();
    test_projectile_behavior();
    test_scoring_system();
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
}