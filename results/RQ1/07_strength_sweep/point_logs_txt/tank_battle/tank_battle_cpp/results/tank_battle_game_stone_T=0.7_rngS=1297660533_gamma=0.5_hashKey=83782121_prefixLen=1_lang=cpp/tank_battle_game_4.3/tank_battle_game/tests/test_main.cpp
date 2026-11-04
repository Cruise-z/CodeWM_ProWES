#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <memory>

// Test basic runtime wiring
void test_game_engine_initialization() {
    GameEngine engine;
    // If we get here without exception, initialization is successful
    assert(true);
}

// Test one small core rule: tank can fire projectile
void test_tank_firing() {
    Tank tank(100, 100);  // Initialize tank at position (100, 100)
    
    // Fire projectile
    auto projectile = tank.fire();
    
    // Verify projectile was created
    assert(projectile != nullptr);
    
    // Verify projectile starts at tank's position
    assert(projectile->get_x() == 100);
    assert(projectile->get_y() == 100);
}

// Test projectile movement and collision
void test_projectile_movement_and_collision() {
    Tank tank(50, 50);
    auto projectile = tank.fire();
    
    // Move projectile
    projectile->move();
    
    // Verify projectile moved
    assert(projectile->get_x() == 51);  // Assuming projectile moves right by 1
    
    // Create a target at collision position
    int target_x = 51;
    int target_y = 50;
    
    // Check collision (simplified check)
    bool hit = projectile->check_collision(target_x, target_y);
    assert(hit == true);
}

// Test scoring system
void test_scoring_system() {
    Score score;
    
    // Initially no points
    assert(score.get_points() == 0);
    
    // Update score
    score.update(100);  // Add 100 points
    
    // Verify score updated
    assert(score.get_points() == 100);
}

int main() {
    try {
        test_game_engine_initialization();
        test_tank_firing();
        test_projectile_movement_and_collision();
        test_scoring_system();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}