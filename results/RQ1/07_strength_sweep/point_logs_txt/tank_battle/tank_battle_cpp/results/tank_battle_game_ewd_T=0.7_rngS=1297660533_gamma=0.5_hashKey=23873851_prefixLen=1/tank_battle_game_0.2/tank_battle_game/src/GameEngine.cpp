#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(5, 5);
    }
    
    // Create another tank for collision testing
    Tank other_tank(100, 100);
    
    // Check collision if projectile exists
    if (projectile_ && projectile_->check_collision(other_tank)) {
        score_->update();
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << "\n";
}