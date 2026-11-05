#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(new Tank(10, 10)), 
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
 * 
 * This method controls the overall game execution flow,
 * including tank movement, projectile updates, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile from the tank
    projectile_ = new Projectile(tank_->x(), tank_->y(), 1, 1);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_ && projectile_->check_collision(11, 11)) {
        // Update score when projectile hits target
        score_->update(1);
    }
    
    std::cout << "Current score: " << score_->get_score() << std::endl;
    std::cout << "Game loop completed." << std::endl;
}