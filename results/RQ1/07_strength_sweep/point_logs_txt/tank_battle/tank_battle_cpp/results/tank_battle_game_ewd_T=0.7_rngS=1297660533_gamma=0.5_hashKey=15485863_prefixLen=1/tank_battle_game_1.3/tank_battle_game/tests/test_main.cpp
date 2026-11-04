#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the core components can be instantiated
    // and that the basic game flow can be initiated
    GameEngine game_engine;
    
    // Verify that the game engine can be created without throwing exceptions
    assert(true); // If we reach here, the constructor worked
}

// Test one small core rule
void test_score_update() {
    // Test the scoring system's ability to update scores
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score by 10 points
    score.update(10);
    assert(score.get_score() == 10);
    
    // Update score by another 5 points
    score.update(5);
    assert(score.get_score() == 15);
    
    // Test negative score updates (if allowed by design)
    score.update(-3);
    assert(score.get_score() == 12);
}

// Test tank functionality
void test_tank_behavior() {
    Tank tank;
    
    // Test that tank can be created
    assert(true); // If we reach here, the tank was created successfully
    
    // Test tank movement (basic functionality)
    tank.move();
    
    // Test tank firing (basic functionality)
    Projectile* projectile = tank.fire();
    
    // Verify that a projectile was created
    assert(projectile != nullptr);
    
    // Clean up dynamically allocated memory
    delete projectile;
}

// Test projectile functionality
void test_projectile_behavior() {
    Projectile projectile;
    
    // Test that projectile can be created
    assert(true); // If we reach here, the projectile was created successfully
    
    // Test projectile movement
    projectile.move();
    
    // Test collision checking (should not crash)
    bool collided = projectile.check_collision();
    assert(collided == false || collided == true); // Just ensure it returns a boolean
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_score_update();
        std::cout << "✓ Score update test passed\n";
        
        test_tank_behavior();
        std::cout << "✓ Tank behavior test passed\n";
        
        test_projectile_behavior();
        std::cout << "✓ Projectile behavior test passed\n";
        
        std::cout << "All protocol-level tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}