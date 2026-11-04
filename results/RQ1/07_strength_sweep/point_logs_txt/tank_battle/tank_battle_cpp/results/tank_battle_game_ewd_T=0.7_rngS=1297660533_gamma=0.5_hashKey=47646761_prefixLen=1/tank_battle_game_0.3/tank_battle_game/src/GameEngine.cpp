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
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game logic
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire().release();
    
    if (projectile_) {
        projectile_->move(20.0f, 20.0f);
        
        // Create a target tank for collision testing
        Tank target_tank(20.0f, 20.0f);
        
        // Check for collision
        if (projectile_->check_collision(target_tank)) {
            score_->update();
        }
        
        // Clean up projectile
        delete projectile_;
        projectile_ = nullptr;
    }
    
    std::cout << "Game ended. Final score: " << score_->getScore() << "\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}