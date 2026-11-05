#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score systems.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile updates, and collision detection until the game ends.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with proper timing, input handling, and rendering
    
    // Move tank
    tank_->move(1, 0);
    
    // Fire projectile
    if (tank_->fire()) {
        // Create projectile at tank position
        projectile_ = new Projectile(tank_->get_x(), tank_->get_y(), 1, 0);
        
        // Move projectile
        projectile_->move();
        
        // Check collision
        if (projectile_->check_collision()) {
            // Update score when projectile hits something
            score_->update(100);
        }
        
        // Clean up projectile
        delete projectile_;
        projectile_ = nullptr;
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << "\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete score_;
    if (projectile_) {
        delete projectile_;
    }
}