#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object.
 */
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    initialize();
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
 * @brief Initialize game components.
 * 
 * Sets up the initial state of the game including creating entities
 * and initializing the score.
 */
void GameEngine::initialize() {
    tank_ = new Tank();
    projectile_ = nullptr;
    score_ = new Score();
}

/**
 * @brief Update game state.
 * 
 * Handles updating all game entities and checking for collisions.
 */
void GameEngine::update() {
    // In a more complex implementation, this would handle:
    // - Tank movement
    // - Projectile movement
    // - Collision detection
    // - Score updates
    
    // For now, we'll just simulate a simple update cycle
    if (tank_ != nullptr) {
        // Example: move tank slightly
        tank_->move(1, 1);
    }
    
    // Example: create and move a projectile if none exists
    if (projectile_ == nullptr) {
        projectile_ = new Projectile(0, 0, 5, 5);
    } else {
        projectile_->move();
    }
    
    // Example: check for collision and update score
    if (projectile_ != nullptr && score_ != nullptr) {
        // Simple collision detection with tank
        auto tank_pos = tank_->get_position();
        auto proj_pos = projectile_->get_position();
        
        // If projectile hits tank (simplified condition)
        if (proj_pos.x >= tank_pos.x && proj_pos.y >= tank_pos.y) {
            score_->update(100);
            delete projectile_;
            projectile_ = nullptr;
        }
    }
}

/**
 * @brief Render game state.
 * 
 * Updates the display or output representation of the game state.
 */
void GameEngine::render() {
    // In a real implementation, this would render the game state to screen
    // For now, we'll just print some debug info
    if (tank_ != nullptr) {
        auto pos = tank_->get_position();
        std::cout << "Tank position: (" << pos.x << ", " << pos.y << ")\n";
    }
    
    if (projectile_ != nullptr) {
        auto pos = projectile_->get_position();
        std::cout << "Projectile position: (" << pos.x << ", " << pos.y << ")\n";
    }
    
    if (score_ != nullptr) {
        std::cout << "Current score: " << score_->get_score() << "\n";
    }
}

/**
 * @brief Run the main game loop.
 * 
 * This method initializes the game state and executes the main game loop
 * until the game ends.
 */
void GameEngine::run() {
    std::cout << "Starting game...\n";
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {
        update();
        render();
        std::cout << "---\n";
    }
    
    std::cout << "Game ended.\n";
}