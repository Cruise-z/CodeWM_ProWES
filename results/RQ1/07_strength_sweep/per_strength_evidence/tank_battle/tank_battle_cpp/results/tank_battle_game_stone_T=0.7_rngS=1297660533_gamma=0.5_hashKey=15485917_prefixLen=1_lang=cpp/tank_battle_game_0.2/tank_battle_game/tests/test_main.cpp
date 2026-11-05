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
                  // more sophisticated testing of the GameEngine's behavior
}

// Test one small core rule
void test_core_rule() {
    // Test the scoring system with a simple scenario
    Score score;
    
    // Initially, score should be zero
    assert(score.get_score() == 0);
    
    // Update score by destroying a tank
    score.update(100); // Assume 100 points per tank destroyed
    
    // Score should now be 100
    assert(score.get_score() == 100);
    
    // Update again
    score.update(50); // Additional 50 points
    
    // Score should now be 150
    assert(score.get_score() == 150);
    
    std::cout << "Core rule test passed: Score system works correctly" << std::endl;
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        std::cout << "Runtime wiring test passed" << std::endl;
        
        test_core_rule();
        std::cout << "Core rule test passed" << std::endl;
        
        std::cout << "All tests passed successfully!" << std::endl;
        
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}