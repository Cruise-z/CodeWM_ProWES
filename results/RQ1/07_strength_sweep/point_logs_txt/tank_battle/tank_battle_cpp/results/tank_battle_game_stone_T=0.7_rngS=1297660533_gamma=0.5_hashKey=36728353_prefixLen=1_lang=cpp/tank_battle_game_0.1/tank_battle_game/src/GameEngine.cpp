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
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        // Move the projectile
        projectile_->move();
        
        // Check for collision
        bool collided = projectile_->check_collision();
        
        if (collided) {
            // Update score when projectile hits something
            score_->update(100);
            std::cout << "Hit detected! Score updated to: " << score_->get_score() << std::endl;
        }
        
        // Clean up projectile
        delete projectile_;
        projectile_ = nullptr;
    }
    
    std::cout << "Game loop finished." << std::endl;
}

GameEngine::~GameEngine() {
    delete tank_;
    delete score_;
}