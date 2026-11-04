#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // This test ensures the GameEngine can be instantiated without issues
    assert(true); // Placeholder for actual test logic if needed
}

// Test core rule: scoring system updates correctly
void test_scoring_system() {
    Score score;
    
    // Initial score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update score again
    score.update(50);
    assert(score.get_score() == 150);
}

// Test core rule: tank movement and firing behavior
void test_tank_behavior() {
    Tank tank;
    
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Move tank
    tank.move(10, 10);
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 10);
    
    // Fire projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
}

// Test core rule: projectile movement and collision detection
void test_projectile_behavior() {
    Projectile projectile(0, 0);
    
    // Initial position
    auto pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Move projectile
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 1); // Assuming upward movement
    
    // Check collision with tank at same position
    Tank tank;
    tank.move(0, 1); // Position the tank where the projectile is
    bool collided = projectile.check_collision(tank);
    assert(collided == true);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_game_engine_instantiation();
        test_scoring_system();
        test_tank_behavior();
        test_projectile_behavior();
        
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}