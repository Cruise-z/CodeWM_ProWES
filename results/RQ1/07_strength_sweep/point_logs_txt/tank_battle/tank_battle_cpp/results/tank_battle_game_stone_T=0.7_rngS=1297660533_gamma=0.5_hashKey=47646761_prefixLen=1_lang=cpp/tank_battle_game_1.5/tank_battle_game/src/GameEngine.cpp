#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100)),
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
    std::cout << "Starting game loop..." << std::endl;
    
    // Move tank
    tank_->move(150, 150);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank at (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    
    // Move projectile
    projectile_->move(200, 200);
    std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
    
    // Check collision
    bool collision = projectile_->check_collision(*tank_);
    std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
    
    // Update score if collision occurred
    if (collision) {
        score_->update();
        std::cout << "Score updated. Current score: " << score_->get_score() 
                  << ", Tanks destroyed: " << score_->get_tanks_destroyed() << std::endl;
    }
    
    std::cout << "Game loop finished." << std::endl;
}