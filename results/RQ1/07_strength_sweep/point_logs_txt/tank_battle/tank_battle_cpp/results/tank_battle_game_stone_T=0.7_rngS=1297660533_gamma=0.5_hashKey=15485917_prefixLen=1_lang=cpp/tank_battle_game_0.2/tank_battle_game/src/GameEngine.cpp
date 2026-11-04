#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 * 
 * Initializes all game components including tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(new Projectile()), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object
 * 
 * Cleans up any resources held by the game components.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    tank_->move();
    
    // Simulate firing a projectile
    if (tank_->fire()) {
        // In a real implementation, this would involve creating a projectile
        // and managing its lifecycle through the game engine
        projectile_->move();
        
        if (projectile_->check_collision()) {
            score_->update(100); // Award points for destroying an enemy
        }
    }
    
    std::cout << "Current score: " << score_->get_score() << std::endl;
    std::cout << "Game loop completed." << std::endl;
}