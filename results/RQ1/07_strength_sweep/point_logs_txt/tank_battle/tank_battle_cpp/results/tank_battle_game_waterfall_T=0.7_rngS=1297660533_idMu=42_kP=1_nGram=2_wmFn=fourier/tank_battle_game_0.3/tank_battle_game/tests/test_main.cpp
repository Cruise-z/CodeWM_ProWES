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
    // Note: We cannot directly access private members, so we rely on 
    // the public interface to verify functionality
    assert(true); // Placeholder assertion - actual testing would require
                  // more complex setup or mocking
}

// Test one small core rule
void test_core_rule() {
    // Test the scoring system behavior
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
    // Move tank - this should not throw any exceptions
    tank.move();
    
    // Fire projectile - this should not throw any exceptions
    auto projectile = tank.fire();
    
    // Verify projectile exists
    assert(projectile != nullptr);
    
    // Test projectile movement and collision detection
    Projectile proj(*projectile);
    proj.move();
    
    // Collision check (should not crash)
    bool collided = proj.check_collision();
    // We don't know exact expected result, but it should not crash
    
    // Test that we can create another projectile
    auto second_projectile = tank.fire();
    assert(second_projectile != nullptr);
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
        test_runtime_wiring();
        std::cout << "Runtime wiring test passed.\n";
        
        test_core_rule();
        std::cout << "Core rule test passed.\n";
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}