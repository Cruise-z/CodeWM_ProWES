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
    assert(true); // Placeholder for actual functionality
}

// Test core rule: Tank movement and firing
void test_tank_behavior() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test movement
    tank.move(10, 20);
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 20);
    
    // Test firing (should create a projectile)
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test core rule: Projectile movement and collision detection
void test_projectile_behavior() {
    Projectile proj(0, 0);
    
    // Test initial position
    auto pos = proj.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test movement
    proj.move();
    pos = proj.get_position();
    assert(pos.x == 0 && pos.y == 1); // Assuming upward movement
    
    // Test collision with tank at same position
    Tank tank;
    tank.move(0, 1); // Move tank to same position as projectile
    bool collided = proj.check_collision(tank);
    assert(collided == true);
}

// Test core rule: Scoring system
void test_score_behavior() {
    Score score;
    
    // Test initial score
    assert(score.get_points() == 0);
    
    // Test updating score
    score.update(100);
    assert(score.get_points() == 100);
    
    // Test multiple updates
    score.update(50);
    assert(score.get_points() == 150);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_game_engine_instantiation();
        std::cout << "✓ Game engine instantiation test passed\n";
        
        test_tank_behavior();
        std::cout << "✓ Tank behavior test passed\n";
        
        test_projectile_behavior();
        std::cout << "✓ Projectile behavior test passed\n";
        
        test_score_behavior();
        std::cout << "✓ Score behavior test passed\n";
        
        std::cout << "All tests passed successfully!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}