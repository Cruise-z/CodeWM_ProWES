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
      score_(new Score()) {
}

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
 * This method initializes the game state and runs the primary game loop
 * until the game ends.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    tank_->move(10, 20);
    std::cout << "Tank moved to position: (" 
              << tank_->get_position().first 
              << ", " 
              << tank_->get_position().second 
              << ")" << std::endl;
    
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired!" << std::endl;
        projectile_->move();
        std::cout << "Projectile moved to position: (" 
                  << projectile_->get_position().first 
                  << ", " 
                  << projectile_->get_position().second 
                  << ")" << std::endl;
        
        // Simulate a hit
        if (projectile_->check_collision(10, 21)) {
            score_->update();
            std::cout << "Hit detected! Score: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}