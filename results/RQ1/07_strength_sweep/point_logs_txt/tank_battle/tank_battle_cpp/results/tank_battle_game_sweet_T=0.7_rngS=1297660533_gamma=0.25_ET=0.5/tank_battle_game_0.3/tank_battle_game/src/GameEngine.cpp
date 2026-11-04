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
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Move tank
    tank_->move(1.0f, 1.0f);
    
    // Fire projectile
    projectile_ = tank_->fire().release();
    
    // Move projectile
    if (projectile_) {
        projectile_->move(1.0f, 1.0f);
    }
    
    // Check collision (this is a simplified test case)
    if (projectile_ && tank_) {
        bool collision = projectile_->check_collision(*tank_);
        if (collision) {
            score_->update();
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
    
    // Clean up
    delete tank_;
    delete projectile_;
    delete score_;
}