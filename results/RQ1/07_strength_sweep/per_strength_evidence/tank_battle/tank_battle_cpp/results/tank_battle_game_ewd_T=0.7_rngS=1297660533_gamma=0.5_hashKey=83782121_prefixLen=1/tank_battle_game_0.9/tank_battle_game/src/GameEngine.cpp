#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * This method initializes the game state and executes the main game loop,
 * handling updates to tank positions, projectile movements, and collision detection.
 */
void GameEngine::run() {
    std::cout << "Starting tank game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, timing, etc.
    tank_->move(10, 20);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        // Move projectile
        projectile_->move();
        
        // Check collision (simple example)
        if (projectile_->check_collision(10, 21)) {
            score_->update(1); // Award points for hit
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game ended." << std::endl;
}