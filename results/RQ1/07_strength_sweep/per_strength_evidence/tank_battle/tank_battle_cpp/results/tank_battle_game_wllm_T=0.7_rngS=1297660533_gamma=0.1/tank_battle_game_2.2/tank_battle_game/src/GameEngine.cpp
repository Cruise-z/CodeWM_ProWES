#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize game entities
    tank_ = new Tank(0.0f, 0.0f);
    projectile_ = new Projectile();
    score_ = new Score();
}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the primary game loop
 * until the game ends. It handles updating game entities and managing
 * game flow.
 */
void GameEngine::run() {
    // Example game loop logic
    std::cout << "Game engine running..." << std::endl;
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    Projectile* fired_projectile = tank_->fire(1.0f, 1.0f);
    
    // Move the fired projectile
    if (fired_projectile != nullptr) {
        fired_projectile->move();
    }
    
    // Check for collisions
    if (fired_projectile != nullptr) {
        bool collision = fired_projectile->check_collision(*projectile_);
        if (collision) {
            // Update score when collision occurs
            score_->update(1);
        }
    }
    
    // Print current score
    std::cout << "Current score: " << score_->get_score() << std::endl;
}