#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {}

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
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Move tank
    tank_->move(10, 10);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire().release(); // Transfer ownership to raw pointer
    std::cout << "Projectile fired from tank" << std::endl;
    
    // Move projectile
    if (projectile_) {
        projectile_->move(5, 5);
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Check collision (simplified for this example)
        Tank other_tank(15, 15);
        bool collision = projectile_->check_collision(other_tank);
        std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
        
        // Update score if collision occurred
        if (collision) {
            score_->update();
            std::cout << "Score updated. Tanks destroyed: " << score_->get_tanks_destroyed() << std::endl;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}