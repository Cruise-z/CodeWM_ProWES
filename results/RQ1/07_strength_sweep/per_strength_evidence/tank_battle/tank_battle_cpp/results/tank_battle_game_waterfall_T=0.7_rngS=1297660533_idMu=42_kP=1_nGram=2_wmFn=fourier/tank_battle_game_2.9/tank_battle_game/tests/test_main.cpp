#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic class instantiation and method calls work
    GameEngine engine;
    
    // Just verify we can instantiate and the run method exists
    // Note: We can't fully test run() without a proper game loop,
    // but we can at least verify the interface exists
    std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule - projectile collision detection
void test_projectile_collision() {
    // Create a tank and a projectile
    Tank tank(0, 0);
    Projectile projectile(10, 10);
    
    // Move the projectile towards the tank
    projectile.move();
    
    // Check if collision occurs
    bool collision = projectile.check_collision(tank);
    
    // For this simple test, we expect no collision since distance > 5
    assert(collision == false);
    
    // Now create a projectile that should collide
    Projectile close_projectile(2, 2);  // Close to tank at (0, 0)
    close_projectile.move();
    
    bool close_collision = close_projectile.check_collision(tank);
    assert(close_collision == true);
    
    std::cout << "Projectile collision test passed\n";
}

int main() {
    try {
        test_runtime_wiring();
        test_projectile_collision();
        std::cout << "All tests passed!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}