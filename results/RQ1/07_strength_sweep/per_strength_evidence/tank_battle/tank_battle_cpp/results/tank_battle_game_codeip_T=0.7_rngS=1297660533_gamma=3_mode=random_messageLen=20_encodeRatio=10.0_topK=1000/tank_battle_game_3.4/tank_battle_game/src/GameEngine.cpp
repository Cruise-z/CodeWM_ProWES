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
 * @brief Run the main game loop
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Move tank to a new position
    tank_->move(10.0f, 20.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        
        // Check collision with target at (2, 0) with radius 0.5
        bool hit = projectile_->check_collision(2.0f, 0.0f, 0.5f);
        
        if (hit) {
            // Update score when hit
            score_->update(100);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game ended!" << std::endl;
}