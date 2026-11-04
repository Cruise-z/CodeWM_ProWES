#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score system.
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_->move(1, 0);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Move projectile
    if (projectile_) {
        projectile_->move(1, 0);
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision
        bool collision = projectile_->check_collision(tank_->get_x(), tank_->get_y());
        if (collision) {
            std::cout << "Projectile hit tank!\n";
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        } else {
            std::cout << "No collision detected.\n";
        }
    }
    
    std::cout << "Game loop finished.\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}