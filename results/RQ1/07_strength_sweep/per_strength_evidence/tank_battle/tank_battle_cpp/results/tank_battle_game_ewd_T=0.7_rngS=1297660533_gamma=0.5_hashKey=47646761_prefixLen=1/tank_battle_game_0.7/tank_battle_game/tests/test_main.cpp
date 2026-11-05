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

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0) and fire a projectile
    Tank tank(0, 0);
    auto projectile = tank.fire();
    
    // Move projectile to a position where it should collide with tank
    // Since tank is at (0, 0), move projectile to (0, 0) to trigger collision
    projectile->move();
    
    // Create another tank at (10, 10) to serve as target
    Tank target_tank(10, 10);
    
    // Check if collision occurs
    bool collision_occurred = projectile->check_collision(target_tank);
    
    // Since projectile is at (0, 0) and target tank is at (10, 10),
    // no collision should occur with default parameters
    assert(!collision_occurred && "Unexpected collision detected");
    
    // Now let's test with a projectile positioned at the same location as target
    Projectile* test_projectile = new Projectile(10, 10);
    bool collision_expected = test_projectile->check_collision(target_tank);
    assert(collision_expected && "Expected collision not detected");
    
    delete test_projectile;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initially score should be zero
    assert(score.get_score() == 0 && "Initial score should be zero");
    
    // Update score
    score.update(100);
    
    // Check if score was updated correctly
    assert(score.get_score() == 100 && "Score update failed");
    
    // Update again
    score.update(50);
    
    // Final score should be 150
    assert(score.get_score() == 150 && "Score increment failed");
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed\n";
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed\n";
        
        std::cout << "All protocol-level tests passed!\n";
        
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
    
    return 0;
}