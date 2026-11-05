#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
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
    tank_ = new Tank();
    projectile_ = new Projectile();
    score_ = new Score();
}

/**
 * @brief Update game state
 * 
 * Handles the logic for moving tanks, updating projectiles,
 * and checking for collisions.
 */
void GameEngine::update() {
    tank_->move();
    
    if (tank_->fire()) {
        // In a real implementation, this would create a new projectile
        // For now, we just reset the existing one
        delete projectile_;
        projectile_ = new Projectile();
    }
    
    projectile_->move();
    
    if (projectile_->check_collision()) {
        score_->update(100); // Award points for hitting something
    }
}

/**
 * @brief Render game state
 * 
 * Updates the visual representation of the game (placeholder for now).
 */
void GameEngine::render() {
    // Placeholder for rendering logic
    // In a real implementation, this would update the display
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the overall game execution flow,
 * including tank movement, projectile handling, and scoring updates.
 */
void GameEngine::run() {
    // Main game loop
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game ticks for demo
        update();
        render();
    }
}