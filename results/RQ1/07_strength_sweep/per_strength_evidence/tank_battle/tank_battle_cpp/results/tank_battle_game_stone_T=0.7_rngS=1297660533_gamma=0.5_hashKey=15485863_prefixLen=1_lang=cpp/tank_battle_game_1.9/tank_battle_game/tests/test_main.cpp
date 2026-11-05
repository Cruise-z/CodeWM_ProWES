#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <memory>

// Test basic runtime wiring
void test_runtime_wiring() {
    // Verify that we can create a GameEngine instance
    GameEngine engine;
    
    // Verify that we can create a Tank instance
    Tank tank;
    
    // Verify that we can create a Projectile instance
    Projectile projectile;
    
    // Verify that we can create a Score instance
    Score score;
    
    // All creations should succeed without exceptions
    assert(true); // Placeholder assertion
}

// Test one small core rule: Tank movement and firing
void test_tank_behavior() {
    Tank tank;
    
    // Test initial position
    auto initial_pos = tank.get_position();
    assert(initial_pos.x == 0 && initial_pos.y == 0);
    
    // Test movement
    tank.move(10, 10);
    auto new_pos = tank.get_position();
    assert(new_pos.x == 10 && new_pos.y == 10);
    
    // Test firing - should return a projectile
    auto projectile = tank.fire();
    assert(projectile != nullptr);
    
    // Verify projectile has correct initial position
    auto proj_pos = projectile->get_position();
    assert(proj_pos.x == 10 && proj_pos.y == 10);
}

// Test scoring functionality
void test_scoring_system() {
    Score score;
    
    // Initial score should be zero
    assert(score.get_score() == 0);
    
    // Update score
    score.update(100);
    assert(score.get_score() == 100);
    
    // Update again
    score.update(50);
    assert(score.get_score() == 150);
}

// Test projectile behavior
void test_projectile_movement() {
    Projectile projectile;
    
    // Initial position
    auto initial_pos = projectile.get_position();
    assert(initial_pos.x == 0 && initial_pos.y == 0);
    
    // Move projectile
    projectile.move(5, 5);
    auto new_pos = projectile.get_position();
    assert(new_pos.x == 5 && new_pos.y == 5);
}

int main() {
    try {
        test_runtime_wiring();
        test_tank_behavior();
        test_scoring_system();
        test_projectile_movement();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}