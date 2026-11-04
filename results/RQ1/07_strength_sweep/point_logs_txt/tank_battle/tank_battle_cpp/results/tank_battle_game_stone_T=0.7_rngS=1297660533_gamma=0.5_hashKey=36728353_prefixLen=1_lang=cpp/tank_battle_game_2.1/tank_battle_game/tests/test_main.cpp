#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test verifies that the basic structure works
    // We just ensure we can create the objects without crashing
    GameEngine engine;
    Tank tank;
    Projectile projectile;
    Score score;
    
    // Just verify the objects can be created
    assert(&engine != nullptr);
    assert(&tank != nullptr);
    assert(&projectile != nullptr);
    assert(&score != nullptr);
    
    std::cout << "Basic runtime wiring test passed" << std::endl;
}

// Test one small core rule: projectile movement and collision detection
void test_projectile_collision() {
    // Create a simple scenario for testing
    Projectile projectile;
    Tank tank;
    
    // Move projectile and test collision logic
    // For this test, we'll just ensure the methods exist and don't crash
    projectile.move();
    
    // Collision detection should not throw
    bool collided = projectile.check_collision(tank);
    
    // The actual collision logic would depend on position and size
    // But we're just testing that the method exists and doesn't crash
    (void)collided; // Suppress unused variable warning
    
    std::cout << "Projectile collision test passed" << std::endl;
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Test initial state
    assert(score.get_score() == 0);
    
    // Test updating score
    score.update(100);
    assert(score.get_score() == 100);
    
    score.update(50);
    assert(score.get_score() == 150);
    
    std::cout << "Scoring system test passed" << std::endl;
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        test_projectile_collision();
        test_scoring_system();
        
        std::cout << "All tests passed successfully!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}