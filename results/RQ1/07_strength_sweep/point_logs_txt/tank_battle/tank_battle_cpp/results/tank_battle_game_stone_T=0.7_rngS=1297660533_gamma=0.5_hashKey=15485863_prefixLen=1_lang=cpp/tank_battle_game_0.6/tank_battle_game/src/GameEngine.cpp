#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank(0, 0)), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Move tank to a new position
    tank_->move(5, 5);
    std::cout << "Tank moved to position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank position (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Move projectile
    if (projectile_) {
        projectile_->move(10, 10);
        std::cout << "Projectile moved to position (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision with tank
        bool collision = projectile_->check_collision(tank_->get_x(), tank_->get_y());
        std::cout << "Collision detected: " << (collision ? "Yes" : "No") << "\n";
        
        // Update score if collision occurs
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop completed.\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}