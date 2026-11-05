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
    std::cout << "Starting game loop..." << std::endl;
    
    // Move the tank
    tank_->move(5, 5);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move(10, 10);
        
        // Check collision with a target tank
        Tank target_tank;
        target_tank.set_position(15, 15);
        
        if (projectile_->check_collision(target_tank)) {
            score_->update(100);
            std::cout << "Hit! Score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game loop finished." << std::endl;
}