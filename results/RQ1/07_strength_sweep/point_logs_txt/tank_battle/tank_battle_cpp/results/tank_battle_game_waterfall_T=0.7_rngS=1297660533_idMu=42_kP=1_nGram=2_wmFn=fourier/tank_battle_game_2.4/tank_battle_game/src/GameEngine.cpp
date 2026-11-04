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
 * This method initializes the game state and runs the main loop
 * where game entities interact with each other.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Initialize game state
    tank_->move();
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        // Move projectile
        projectile_->move();
        
        // Simulate collision with tank (for scoring)
        // In a real implementation, this would check actual collision
        // For now, we'll just simulate a hit
        if (projectile_->check_collision(100.0f, 100.0f, 10.0f)) {
            score_->update(100);
            score_->increment_tanks_destroyed();
            std::cout << "Projectile hit! Score: " << score_->get_score() 
                      << ", Tanks destroyed: " << score_->get_tanks_destroyed() << std::endl;
        }
    }
    
    std::cout << "Game loop finished." << std::endl;
}