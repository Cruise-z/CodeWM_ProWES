#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the primary game loop
 * until the game ends. It handles tank movement, projectile firing,
 * collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {  // Simulate 5 game steps for demo
        update_tank();
        update_projectile();
        check_collisions();
        
        std::cout << "Game step " << (i+1) << " completed." << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}

/**
 * @brief Update tank position and handle firing
 */
void GameEngine::update_tank() {
    // Move tank to a new position
    tank_->move(10 + (rand() % 10), 10 + (rand() % 10));
    
    // Occasionally fire a projectile
    if (rand() % 3 == 0) {  // 1 in 3 chance to fire
        projectile_ = tank_->fire().release();  // Release unique_ptr to raw pointer
    }
}

/**
 * @brief Update projectile position
 */
void GameEngine::update_projectile() {
    if (projectile_) {
        // Move projectile
        projectile_->move(5 + (rand() % 5), 5 + (rand() % 5));
    }
}

/**
 * @brief Check for collisions between projectile and tank
 */
void GameEngine::check_collisions() {
    if (projectile_) {
        Position tank_pos = tank_->get_position();
        if (projectile_->check_collision(tank_pos)) {
            std::cout << "Collision detected! Tank hit." << std::endl;
            score_->update(100);  // Award points for hitting tank
            delete projectile_;  // Clean up projectile
            projectile_ = nullptr;
        }
    }
}