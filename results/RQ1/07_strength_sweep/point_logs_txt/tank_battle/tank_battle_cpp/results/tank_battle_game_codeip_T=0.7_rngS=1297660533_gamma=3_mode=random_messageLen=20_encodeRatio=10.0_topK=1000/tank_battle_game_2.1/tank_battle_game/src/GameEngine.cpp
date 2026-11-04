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
      score_(new Score()) {}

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
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Example game loop
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(i * 10.0f, i * 10.0f);
        
        // Fire projectile
        projectile_ = tank_->fire();
        
        if (projectile_) {
            // Move projectile
            projectile_->move();
            
            // Check collision
            bool hit = projectile_->check_collision(50.0f, 50.0f, 5.0f);
            
            if (hit) {
                // Update score
                score_->update(100);
                std::cout << "Hit! Score: " << score_->get_score() << std::endl;
            }
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}