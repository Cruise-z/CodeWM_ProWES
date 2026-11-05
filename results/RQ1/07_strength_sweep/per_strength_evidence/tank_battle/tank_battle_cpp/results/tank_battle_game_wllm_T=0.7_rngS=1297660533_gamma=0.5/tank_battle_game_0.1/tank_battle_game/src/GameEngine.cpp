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
 * until the game ends.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Example game loop logic
    tank_->move(10, 20);
    std::cout << "Tank moved to position (" 
              << tank_->get_position().x << ", " 
              << tank_->get_position().y << ")" << std::endl;
    
    // Fire a projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired!" << std::endl;
        projectile_->move();
        std::cout << "Projectile moved to position (" 
                  << projectile_->get_position().x << ", " 
                  << projectile_->get_position().y << ")" << std::endl;
        
        // Check collision
        bool collided = projectile_->check_collision(10, 21);
        std::cout << "Collision detected: " << (collided ? "yes" : "no") << std::endl;
        
        // Update score (example)
        score_->update(100);
        std::cout << "Score updated to: " << score_->get_score() << std::endl;
    }
    
    std::cout << "Game ended!" << std::endl;
}