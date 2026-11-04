#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // Verify that we can create a GameEngine instance
    GameEngine game_engine;
    
    // Verify that we can create a Tank instance
    Tank tank;
    
    // Verify that we can create a Projectile instance
    Projectile projectile;
    
    // Verify that we can create a Score instance
    Score score;
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule: projectile collision detection
void test_projectile_collision() {
    // Create a tank at position (0, 0)
    Tank tank;
    tank.setPosition(0, 0);
    
    // Create a projectile at position (0, 0) - same position as tank
    Projectile projectile;
    projectile.setPosition(0, 0);
    
    // Check if collision occurs
    bool collision = projectile.checkCollision(tank);
    
    // Expect collision since both are at same position
    assert(collision == true);
    
    // Move projectile away from tank
    projectile.setPosition(5, 5);
    collision = projectile.checkCollision(tank);
    
    // Expect no collision since they are far apart
    assert(collision == false);
    
    std::cout << "Projectile collision test passed" << std::endl;
}

int main() {
    try {
        test_runtime_wiring();
        test_projectile_collision();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}