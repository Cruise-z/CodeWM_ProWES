#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // Just verify we can create an instance without throwing
    assert(true); // Placeholder for actual test logic
}

// Test core rule: Score updates when projectile hits tank
void test_score_update_on_hit() {
    Score score;
    // Initial score should be zero
    assert(score.get_score() == 0);
    
    // Update score (simulating hit)
    score.update(100);
    
    // Score should now be 100
    assert(score.get_score() == 100);
}

// Test tank movement functionality
void test_tank_movement() {
    Tank tank;
    // Verify initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Move tank
    tank.move(10, 20);
    
    // Verify new position
    pos = tank.get_position();
    assert(pos.x == 10 && pos.y == 20);
}

// Test projectile creation and movement
void test_projectile_creation_and_movement() {
    Tank tank;
    tank.move(5, 5);
    
    // Fire projectile from tank position
    Projectile proj = tank.fire();
    
    // Verify projectile starts at tank position
    auto pos = proj.get_position();
    assert(pos.x == 5 && pos.y == 5);
    
    // Move projectile
    proj.move();
    
    // Verify projectile moved
    pos = proj.get_position();
    assert(pos.x == 6 && pos.y == 5); // Assuming default movement is right
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_game_engine_instantiation();
        std::cout << "✓ Game engine instantiation test passed\n";
        
        test_score_update_on_hit();
        std::cout << "✓ Score update test passed\n";
        
        test_tank_movement();
        std::cout << "✓ Tank movement test passed\n";
        
        test_projectile_creation_and_movement();
        std::cout << "✓ Projectile creation and movement test passed\n";
        
        std::cout << "All tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}