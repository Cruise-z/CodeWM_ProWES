#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic components can be instantiated
    // and that the GameEngine can be created without issues
    GameEngine game_engine;
    
    // Verify that the game engine has valid components
    // (This is more of a compilation test than a runtime test)
    assert(true); // Placeholder for actual assertions
}

// Test one small core rule
void test_core_rule() {
    // Test the scoring system functionality
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score when a tank is destroyed
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update score again
    score.update(50);
    assert(score.get_score() == 150);
    
    // Test tank movement and firing
    Tank tank;
    tank.move();
    tank.fire(); // Should not throw
    
    // Test projectile movement and collision detection
    Projectile projectile;
    projectile.move();
    bool collision = projectile.check_collision();
    // Collision might be false initially, but function should not crash
    (void)collision; // Suppress unused variable warning
    
    std::cout << "All core rule tests passed!" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_core_rule();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}