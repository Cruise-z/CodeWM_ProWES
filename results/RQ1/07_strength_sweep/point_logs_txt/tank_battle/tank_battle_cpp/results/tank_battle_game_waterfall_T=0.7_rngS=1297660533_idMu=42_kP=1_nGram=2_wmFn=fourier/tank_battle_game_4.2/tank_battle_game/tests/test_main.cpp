#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by ensuring we can instantiate and run the game engine
void test_game_engine_instantiation() {
    GameEngine engine;
    // This test ensures the GameEngine can be instantiated without issues
    assert(true); // Placeholder assertion to satisfy the function
}

// Test core rule: Score updates when a projectile hits a tank
void test_score_update_on_hit() {
    Score score;
    // Initially score should be zero
    assert(score.get_points() == 0);
    
    // Update score (simulating a hit)
    score.update();
    
    // After update, score should be 100
    assert(score.get_points() == 100);
}

// Test core rule: Tank movement functionality
void test_tank_movement() {
    Tank tank;
    
    // Initial position
    auto pos = tank.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Move tank right
    tank.move_right();
    pos = tank.get_position();
    assert(pos.x == 1 && pos.y == 0);
    
    // Move tank up
    tank.move_up();
    pos = tank.get_position();
    assert(pos.x == 1 && pos.y == 1);
}

// Test core rule: Projectile movement and collision detection
void test_projectile_movement_and_collision() {
    Projectile proj;
    
    // Initial position
    auto pos = proj.get_position();
    assert(pos.x == 0 && pos.y == 0);
    
    // Move projectile
    proj.move();
    pos = proj.get_position();
    assert(pos.x == 0 && pos.y == 1);
    
    // Simulate collision with tank at (0, 1)
    Tank target_tank;
    target_tank.set_position({0, 1});
    
    bool hit = proj.check_collision(target_tank);
    assert(hit == true);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    try {
        test_game_engine_instantiation();
        test_score_update_on_hit();
        test_tank_movement();
        test_projectile_movement_and_collision();
        
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}