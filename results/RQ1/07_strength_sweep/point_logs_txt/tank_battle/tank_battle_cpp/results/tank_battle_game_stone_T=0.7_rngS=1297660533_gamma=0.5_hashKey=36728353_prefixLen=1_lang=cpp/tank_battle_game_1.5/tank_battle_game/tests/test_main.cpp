#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test verifies that the basic components can be instantiated
    // and that the GameEngine can be created without issues
    try {
        GameEngine game_engine;
        assert(true); // If we get here, construction succeeded
    } catch (...) {
        assert(false && "GameEngine construction failed");
    }
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a simple scenario to test projectile collision logic
    Tank tank(100, 100);
    Projectile projectile(100, 100, 10, 10);
    
    // Move projectile to simulate collision
    projectile.move();
    
    // Check if collision occurred
    bool collision = projectile.check_collision();
    
    // For this simple test, we assume collision happens when projectile reaches target
    // In a real implementation, this would depend on more complex logic
    assert(collision == true); // Simple assertion for demonstration
}

// Test scoring system
void test_scoring_system() {
    Score score;
    assert(score.get_score() == 0);
    
    // Simulate destroying a tank
    score.update(100);
    assert(score.get_score() == 100);
    
    score.update(50);
    assert(score.get_score() == 150);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed" << std::endl;
        
        test_projectile_collision();
        std::cout << "✓ Projectile collision test passed" << std::endl;
        
        test_scoring_system();
        std::cout << "✓ Scoring system test passed" << std::endl;
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}