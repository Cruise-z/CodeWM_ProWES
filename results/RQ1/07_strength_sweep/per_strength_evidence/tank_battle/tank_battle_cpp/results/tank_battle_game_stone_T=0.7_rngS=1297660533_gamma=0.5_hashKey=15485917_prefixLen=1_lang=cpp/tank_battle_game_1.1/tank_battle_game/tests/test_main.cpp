#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // If we get here without exception, instantiation worked
    assert(true); // Placeholder for actual test logic
}

// Test one small core rule - ensure tank movement works
void test_tank_movement() {
    Tank tank;
    // Test initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Test movement
    tank.move(10, 10);
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 10);
}

// Test one small core rule - ensure projectile movement works
void test_projectile_movement() {
    Projectile projectile(0, 0, 5, 5);
    auto pos = projectile.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 5 && pos.y == 5);
}

// Test one small core rule - ensure scoring works
void test_scoring() {
    Score score;
    assert(score.get_score() == 0);
    
    score.update(100);
    assert(score.get_score() == 100);
}

int main() {
    try {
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
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}