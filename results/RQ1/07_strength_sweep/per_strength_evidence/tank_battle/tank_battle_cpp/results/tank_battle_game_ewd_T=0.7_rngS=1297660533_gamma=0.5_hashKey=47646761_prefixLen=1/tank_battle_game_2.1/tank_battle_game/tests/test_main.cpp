#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can instantiate and run the game engine
void test_game_engine_initialization() {
    GameEngine engine;
    // If we get here without exception, initialization is successful
    assert(true); // Placeholder assertion
}

// Test one small core rule - test tank movement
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

// Test one small core rule - test projectile creation and movement
void test_projectile_creation_and_movement() {
    Tank tank;
    tank.move(5, 5);
    
    // Fire projectile
    auto projectile = tank.fire();
    
    // Test initial position matches tank position
    auto pos = projectile.get_position();
    assert(pos.x == 5 && pos.y == 5);
    
    // Move projectile
    projectile.move();
    pos = projectile.get_position();
    assert(pos.x == 6 && pos.y == 5); // Assuming forward movement on x-axis
}

// Test one small core rule - test scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial score
    assert(score.get_score() == 0);
    
    // Test score update
    score.update(100);
    assert(score.get_score() == 100);
    
    score.update(50);
    assert(score.get_score() == 150);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_game_engine_initialization();
        std::cout << "✓ Game engine initialization test passed\n";
        
        test_tank_movement();
        std::cout << "✓ Tank movement test passed\n";
        
        test_projectile_creation_and_movement();
        std::cout << "✓ Projectile creation and movement test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All protocol-level tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}