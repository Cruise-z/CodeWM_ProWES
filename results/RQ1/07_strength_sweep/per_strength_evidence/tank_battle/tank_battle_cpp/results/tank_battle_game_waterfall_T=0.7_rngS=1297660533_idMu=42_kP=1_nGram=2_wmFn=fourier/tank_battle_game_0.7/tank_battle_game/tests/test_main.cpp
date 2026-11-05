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
        // If we get here without exception, the wiring is working
        assert(true);
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: Tank movement and firing
void test_tank_behavior() {
    // Test that a tank can be created and moved
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0 && "Tank should start at origin");
    
    // Test movement
    tank.move(10, 10);
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 10 && "Tank should move to new position");
    
    // Test firing (should create a projectile)
    auto projectile = tank.fire();
    assert(projectile != nullptr && "Firing should create a projectile");
    
    // Test that the projectile has correct initial position
    auto proj_pos = projectile->get_position();
    assert(proj_pos.x == 10 && proj_pos.y == 10 && "Projectile should start at tank position");
}

// Test one small core rule: Projectile movement and collision
void test_projectile_behavior() {
    // Create a projectile at a starting position
    Projectile projectile(5, 5);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 5 && pos.y == 5 && "Projectile should start at correct position");
    
    // Test movement
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 5 && pos.y == 6 && "Projectile should move up by 1 unit");
    
    // Test collision detection with a target at the same position
    bool hit = projectile.check_collision(5, 6);
    assert(hit && "Projectile should detect collision with target");
    
    // Test collision detection with a different position
    hit = projectile.check_collision(10, 10);
    assert(!hit && "Projectile should not detect collision with distant target");
}

// Test one small core rule: Scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0 && "Initial score should be zero");
    
    // Test updating score
    score.update(100);
    assert(score.get_score() == 100 && "Score should increase by 100");
    
    score.update(50);
    assert(score.get_score() == 150 && "Score should increase by 50");
    
    // Test getting number of destroyed tanks
    assert(score.get_destroyed_tanks() == 0 && "No tanks should be destroyed initially");
    
    // Test destroying a tank
    score.destroy_tank();
    assert(score.get_destroyed_tanks() == 1 && "One tank should be destroyed");
    assert(score.get_score() == 150 && "Score should remain unchanged after tank destruction");
    
    score.destroy_tank();
    assert(score.get_destroyed_tanks() == 2 && "Two tanks should be destroyed");
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_tank_behavior();
        std::cout << "✓ Tank behavior test passed\n";
        
        test_projectile_behavior();
        std::cout << "✓ Projectile behavior test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All protocol tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}