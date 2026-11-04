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
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test movement
    tank.move(10, 10);
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 10);
    
    // Test firing - should create a projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
    
    // Test that projectile has correct initial position
    auto proj_pos = projectile->get_position();
    assert(proj_pos.x == 10 && proj_pos.y == 10);
}

// Test projectile movement and collision
void test_projectile_behavior() {
    Projectile projectile(0, 0);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 1); // Assuming upward movement
    
    // Test collision detection (should return false initially)
    bool collided = projectile.check_collision(100, 100);
    assert(!collided);
    
    // Test collision when at same position
    projectile = Projectile(50, 50);
    collided = projectile.check_collision(50, 50);
    assert(collided);
}

// Test scoring system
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