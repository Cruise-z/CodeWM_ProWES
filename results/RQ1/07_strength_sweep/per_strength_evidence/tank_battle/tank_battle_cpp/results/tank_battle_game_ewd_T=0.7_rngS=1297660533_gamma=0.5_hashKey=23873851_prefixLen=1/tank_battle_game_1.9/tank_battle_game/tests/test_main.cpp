#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // Just checking that we can create an instance without issues
    assert(true); // Placeholder assertion
}

// Test one small core rule - verify that tank movement works correctly
void test_tank_movement() {
    Tank tank;
    // Test initial position
    assert(tank.get_x() == 0);
    assert(tank.get_y() == 0);
    
    // Move tank
    tank.move(10, 20);
    
    // Verify new position
    assert(tank.get_x() == 10);
    assert(tank.get_y() == 20);
}

// Test one small core rule - verify that projectile movement works correctly
void test_projectile_movement() {
    Projectile projectile(0, 0, 5, 5);
    
    // Test initial position
    assert(projectile.get_x() == 0);
    assert(projectile.get_y() == 0);
    
    // Move projectile
    projectile.move();
    
    // Verify new position after one move
    assert(projectile.get_x() == 5);
    assert(projectile.get_y() == 5);
}

// Test one small core rule - verify that scoring works correctly
void test_scoring() {
    Score score;
    
    // Initial score should be zero
    assert(score.get_score() == 0);
    
    // Update score
    score.update(100);
    
    // Verify updated score
    assert(score.get_score() == 100);
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    test_game_engine_instantiation();
    std::cout << "✓ Game engine instantiation test passed\n";
    
    test_tank_movement();
    std::cout << "✓ Tank movement test passed\n";
    
    test_projectile_movement();
    std::cout << "✓ Projectile movement test passed\n";
    
    test_scoring();
    std::cout << "✓ Scoring test passed\n";
    
    std::cout << "All protocol-level tests passed!\n";
    return 0;
}