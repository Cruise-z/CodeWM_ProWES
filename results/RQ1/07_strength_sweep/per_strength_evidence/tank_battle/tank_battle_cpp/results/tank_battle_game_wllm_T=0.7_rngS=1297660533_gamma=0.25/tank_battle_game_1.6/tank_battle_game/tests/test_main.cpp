#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
    // Test that we can create a GameEngine instance
    GameEngine game_engine;
    
    // Test that we can create a Tank instance
    Tank tank;
    
    // Test that we can create a Projectile instance
    Projectile projectile;
    
    // Test that we can create a Score instance
    Score score;
    
    // Verify that the objects can be instantiated without throwing exceptions
    assert(true); // If we reach here, instantiation was successful
}

// Test one small core rule: Tank movement and firing functionality
void test_tank_functionality() {
    Tank tank;
    
    // Test initial position
    auto initial_pos = tank.get_position();
    assert(initial_pos.x == 0 && initial_pos.y == 0);
    
    // Test movement
    tank.move(10, 20);
    auto new_pos = tank.get_position();
    assert(new_pos.x == 10 && new_pos.y == 20);
    
    // Test firing - should return a projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test one small core rule: Projectile movement and collision detection
void test_projectile_functionality() {
    Projectile projectile;
    
    // Test initial state
    auto pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 1); // Assuming upward movement
    
    // Test collision detection (should return false initially)
    bool collided = projectile.check_collision();
    assert(!collided);
}

// Test one small core rule: Scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update(100);
    assert(score.get_score() == 100);
    
    // Test multiple updates
    score.update(50);
    assert(score.get_score() == 150);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed" << std::endl;
        
        // Test tank functionality
        test_tank_functionality();
        std::cout << "✓ Tank functionality test passed" << std::endl;
        
        // Test projectile functionality
        test_projectile_functionality();
        std::cout << "✓ Projectile functionality test passed" << std::endl;
        
        // Test scoring system
        test_scoring_system();
        std::cout << "✓ Scoring system test passed" << std::endl;
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}