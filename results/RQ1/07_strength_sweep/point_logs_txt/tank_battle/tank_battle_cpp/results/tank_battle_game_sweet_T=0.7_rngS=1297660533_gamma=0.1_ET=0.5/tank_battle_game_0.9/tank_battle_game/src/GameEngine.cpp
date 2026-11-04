#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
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
 * This method orchestrates the game execution by calling the appropriate
 * methods on the managed entities in the correct sequence.
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Move the tank
    tank_->move(5.0f, 5.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire().release();
    std::cout << "Projectile fired from tank" << std::endl;
    
    // Move the projectile
    projectile_->move();
    std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    
    // Check collision with a dummy tank
    Tank dummy_tank(10.0f, 10.0f);
    bool collided = projectile_->check_collision(dummy_tank);
    std::cout << "Collision detected: " << (collided ? "yes" : "no") << std::endl;
    
    // Update score if collision occurred
    if (collided) {
        score_->update();
        std::cout << "Score updated. Current score: " << score_->get_score() 
                  << ", Tanks destroyed: " << score_->get_tanks_destroyed() << std::endl;
    }
    
    std::cout << "Game loop completed." << std::endl;
}