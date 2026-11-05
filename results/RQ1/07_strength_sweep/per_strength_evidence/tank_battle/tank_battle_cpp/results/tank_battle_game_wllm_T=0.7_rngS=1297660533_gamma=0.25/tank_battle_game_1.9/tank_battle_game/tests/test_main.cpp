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
    assert(initial_pos.x == 0);
    assert(initial_pos.y == 0);
    
    // Test moving the tank
    tank.move(10, 10);
    auto new_pos = tank.get_position();
    assert(new_pos.x == 10);
    assert(new_pos.y == 10);
    
    // Test firing a projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
    
    // Verify projectile has correct initial position
    auto proj_pos = projectile->get_position();
    assert(proj_pos.x == 10);  // Should match tank's position after moving
    assert(proj_pos.y == 10);
}

// Test one small core rule: Projectile movement and collision detection
void test_projectile_functionality() {
    Projectile projectile(0, 0);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0);
    assert(pos.y == 0);
    
    // Test moving the projectile
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 0);  // Default movement is along y-axis
    assert(pos.y == 1);
    
    // Test collision detection (should return false initially)
    bool collided = projectile.check_collision(5, 5);
    assert(collided == false);
    
    // Test collision when projectile is at same position as target
    Projectile projectile2(5, 5);
    bool collided2 = projectile2.check_collision(5, 5);
    assert(collided2 == true);
}

// Test one small core rule: Scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update(10);
    assert(score.get_score() == 10);
    
    // Test updating score again
    score.update(5);
    assert(score.get_score() == 15);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_tank_functionality();
        std::cout << "✓ Tank functionality test passed\n";
        
        test_projectile_functionality();
        std::cout << "✓ Projectile functionality test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}