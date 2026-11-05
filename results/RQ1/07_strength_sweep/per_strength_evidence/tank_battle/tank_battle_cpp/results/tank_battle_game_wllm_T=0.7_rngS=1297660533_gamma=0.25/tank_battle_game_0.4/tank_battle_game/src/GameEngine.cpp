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
    std::cout << "Starting tank game...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain actual game logic
    // such as input handling, physics updates, rendering, etc.
    
    // Move tank
    tank_->move(10.0f, 10.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire projectile
    projectile_ = tank_->fire().release(); // Release unique_ptr to raw pointer for simplicity
    if (projectile_) {
        std::cout << "Projectile fired from tank\n";
        
        // Move projectile
        projectile_->move(20.0f, 20.0f);
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision (this is just an example - in practice you'd have multiple tanks)
        Tank test_tank(20.0f, 20.0f); // Same position as projectile
        bool collision = projectile_->check_collision(test_tank);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << "\n";
        
        // Update score if collision occurred
        if (collision) {
            score_->update();
            std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game ended.\n";
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}