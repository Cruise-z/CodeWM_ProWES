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
 * 
 * This method orchestrates the entire game flow including:
 * - Tank movement
 * - Tank firing
 * - Projectile movement
 * - Collision detection
 * - Score updates
 */
void GameEngine::run() {
    // Example game loop logic
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_->move(10, 10);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire projectile
    projectile_ = tank_->fire(20, 20);
    std::cout << "Projectile fired\n";
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision with a target
        Tank target(20, 20);
        if (projectile_->check_collision(target.get_x(), target.get_y())) {
            std::cout << "Projectile hit target!\n";
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        } else {
            std::cout << "Projectile missed target.\n";
        }
    }
    
    std::cout << "Game loop ended.\n";
}