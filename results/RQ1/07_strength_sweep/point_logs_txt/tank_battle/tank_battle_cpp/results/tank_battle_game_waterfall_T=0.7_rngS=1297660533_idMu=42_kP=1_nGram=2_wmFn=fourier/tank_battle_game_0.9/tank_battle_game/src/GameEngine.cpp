#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method starts the game execution and manages the game lifecycle,
 * including tank movement, projectile handling, and score updates.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Move tank to a new position
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_) {
        // Move projectile
        projectile_->move();
        
        // Check collision with target at (10,10)
        if (projectile_->check_collision(10, 10)) {
            // Update score when projectile hits target
            score_->update(100);
            std::cout << "Hit! Score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended!" << std::endl;
}