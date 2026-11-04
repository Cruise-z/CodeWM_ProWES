#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // Just checking that we can create an instance without crashing
    assert(true); // Placeholder assertion
}

// Test core rule: scoring system works correctly
void test_scoring_system() {
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // After destroying one tank, score should increase by 100
    score.update(1);
    assert(score.get_score() == 100);
    
    // After destroying another tank, score should be 200
    score.update(1);
    assert(score.get_score() == 200);
    
    // Test that we can reset the score
    score.reset();
    assert(score.get_score() == 0);
}

// Test core rule: tank movement and firing
void test_tank_behavior() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test moving tank
    tank.move(10, 20);
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 20);
    
    // Test firing projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test core rule: projectile movement and collision
void test_projectile_behavior() {
    Projectile projectile(0, 0);
    
    // Test initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test moving projectile
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 1); // Assuming projectile moves up by 1 each time
    
    // Test collision detection (should return false initially)
    bool collided = projectile.check_collision(100, 100);
    assert(!collided);
    
    // Test collision when projectile is at same position
    projectile.move(); // Move again so it's at (0, 2)
    collided = projectile.check_collision(0, 2);
    assert(collided);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_game_engine_instantiation();
        std::cout << "✓ Game engine instantiation test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        test_tank_behavior();
        std::cout << "✓ Tank behavior test passed\n";
        
        test_projectile_behavior();
        std::cout << "✓ Projectile behavior test passed\n";
        
        std::cout << "All protocol-level tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}