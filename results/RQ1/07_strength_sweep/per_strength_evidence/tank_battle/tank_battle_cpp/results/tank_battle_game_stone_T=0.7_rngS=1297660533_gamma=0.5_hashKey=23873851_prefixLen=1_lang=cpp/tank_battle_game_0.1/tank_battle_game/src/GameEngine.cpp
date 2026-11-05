#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize game components
    tank_ = new Tank(0, 0);
    score_ = new Score();
}

/**
 * @brief Destroy the Game Engine object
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
 * including updating game state, handling user input, and rendering updates.
 */
void GameEngine::run() {
    // Simple game loop for demonstration purposes
    std::cout << "Starting tank game...\n";
    
    // Move tank to a new position
    tank_->move(10, 10);
    std::cout << "Tank moved to position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Move projectile
    projectile_->move();
    std::cout << "Projectile moved to position (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
    
    // Check for collision
    bool collision = projectile_->check_collision(tank_->get_x(), tank_->get_y());
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << "\n";
    
    // Update score if collision occurred
    if (collision) {
        score_->update();
        std::cout << "Score updated. Current score: " << score_->get_score() 
                  << ", Tanks destroyed: " << score_->get_tanks_destroyed() << "\n";
    }
    
    std::cout << "Game ended.\n";
}