#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile firing,
 * projectile movement, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Move the tank
    tank_->move(5, 5);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire(10, 10);
    std::cout << "Projectile fired!" << std::endl;
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check for collision with a target tank
        Tank target_tank(10, 10);
        if (projectile_->check_collision(target_tank)) {
            std::cout << "Projectile hit target tank!" << std::endl;
            score_->update(100);
            std::cout << "Score updated! Current score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended!" << std::endl;
}