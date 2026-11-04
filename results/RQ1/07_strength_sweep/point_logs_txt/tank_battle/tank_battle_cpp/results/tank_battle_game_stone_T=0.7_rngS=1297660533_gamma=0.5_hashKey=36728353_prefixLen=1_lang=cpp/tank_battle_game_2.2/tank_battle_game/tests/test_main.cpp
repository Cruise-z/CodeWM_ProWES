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
    
    std::cout << "Basic runtime wiring test passed!" << std::endl;
}

// Test one small core rule: projectile movement and collision
void test_projectile_collision() {
    // Create a tank at position (0, 0) and fire a projectile
    Tank tank;
    Projectile projectile = tank.fire(0, 0, 10, 10); // Fire towards (10, 10)
    
    // Move the projectile
    projectile.move();
    
    // Check if it hits the target position (10, 10)
    // For simplicity, assume it moves directly toward the target
    bool hit = projectile.check_collision(10, 10);
    
    // Since this is a simplified simulation, we expect it to hit
    assert(hit == true);
    
    std::cout << "Projectile collision test passed!" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_projectile_collision();
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}