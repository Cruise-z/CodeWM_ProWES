#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {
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
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_->move(1);
    std::cout << "Tank position: " << tank_->get_position() << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired at position: " << projectile_->get_position() << std::endl;
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved to position: " << projectile_->get_position() << std::endl;
        
        // Check collision
        bool hit = projectile_->check_collision(tank_->get_position());
        std::cout << "Collision detected: " << (hit ? "yes" : "no") << std::endl;
        
        // Update score
        score_->update(hit);
        std::cout << "Current score: " << score_->get_score() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}