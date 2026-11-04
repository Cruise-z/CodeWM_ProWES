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
 * This method initializes the game state and runs the primary game loop
 * until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    std::cout << "Game started!" << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input processing, updates, rendering, etc.
    
    // Move tank
    tank_->move(10.0f, 10.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank" << std::endl;
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check collision (this is just an example - in practice you'd have multiple projectiles)
        Projectile test_projectile(10.0f, 10.0f, 0.0f, 0.0f);
        if (projectile_->check_collision(test_projectile)) {
            std::cout << "Projectile hit target!" << std::endl;
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_points() << std::endl;
        }
    }
    
    std::cout << "Game ended!" << std::endl;
}