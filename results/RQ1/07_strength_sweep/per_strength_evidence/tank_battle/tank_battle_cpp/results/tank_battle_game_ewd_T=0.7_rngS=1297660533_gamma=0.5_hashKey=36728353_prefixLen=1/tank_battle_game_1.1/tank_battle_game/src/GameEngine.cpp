#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    initialize();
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
 * @brief Initialize game components
 * 
 * Sets up the initial state of all game entities.
 */
void GameEngine::initialize() {
    // Create game entities with default positions
    tank_ = new Tank(100, 100);
    projectile_ = nullptr;
    score_ = new Score();
}

/**
 * @brief Update game state
 * 
 * Handles the core game logic including tank movement, projectile physics,
 * and collision detection.
 */
void GameEngine::update() {
    // Move the tank
    tank_->move(10, 0);  // Move right
    
    // Fire projectile if not already fired
    if (projectile_ == nullptr) {
        projectile_ = tank_->fire(200, 100);
    }
    
    // Move projectile if exists
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision
        if (projectile_->check_collision()) {
            // Update score when projectile hits target
            score_->update(100);
            
            // Clean up projectile after collision
            delete projectile_;
            projectile_ = nullptr;
        }
    }
}

/**
 * @brief Render game state
 * 
 * Updates the visual representation of the game (placeholder for future implementation).
 */
void GameEngine::render() {
    // Placeholder for rendering logic
    // In a real implementation, this would update the display
    std::cout << "Rendering game state...\n";
    if (tank_) {
        std::cout << "Tank at (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    }
    if (projectile_) {
        std::cout << "Projectile at (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
    }
    if (score_) {
        std::cout << "Current score: " << score_->get_score() << "\n";
    }
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by managing tank movements,
 * projectile updates, collision detection, and score tracking.
 */
void GameEngine::run() {
    std::cout << "Starting game...\n";
    
    // Game loop
    for (int i = 0; i < 5; ++i) {
        std::cout << "\n--- Game Step " << i+1 << " ---\n";
        update();
        render();
    }
    
    std::cout << "\nGame ended. Final score: " << score_->get_score() << "\n";
}