#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object.
 * 
 * Initializes the game engine with default settings and creates
 * the necessary game entities.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object.
 * 
 * Cleans up any resources managed by the game engine.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and scoring updates.
 * This method will continue running until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Game started!\n";
    
    // Example game loop - in a real implementation this would be more complex
    // and likely involve input handling, timing, etc.
    update_tank();
    update_projectile();
    check_collisions();
    
    std::cout << "Game ended.\n";
}

/**
 * @brief Update tank state.
 * 
 * Handles the tank's movement and firing logic.
 */
void GameEngine::update_tank() {
    // Move tank to a new position
    tank_->move(10, 10);
    
    // Fire a projectile
    projectile_ = tank_->fire(20, 20);
}

/**
 * @brief Update projectile state.
 * 
 * Handles the projectile's movement and collision detection.
 */
void GameEngine::update_projectile() {
    if (projectile_ != nullptr) {
        projectile_->move();
    }
}

/**
 * @brief Check for collisions between entities.
 * 
 * Detects if the projectile has hit a target and updates the score accordingly.
 */
void GameEngine::check_collisions() {
    if (projectile_ != nullptr) {
        // Simple collision check - in a real game this would be more sophisticated
        auto projectile_pos = projectile_->get_position();
        if (projectile_->check_collision(20, 20)) {
            score_->update(100);
            std::cout << "Hit! Score: " << score_->get_score() << "\n";
        }
    }
}