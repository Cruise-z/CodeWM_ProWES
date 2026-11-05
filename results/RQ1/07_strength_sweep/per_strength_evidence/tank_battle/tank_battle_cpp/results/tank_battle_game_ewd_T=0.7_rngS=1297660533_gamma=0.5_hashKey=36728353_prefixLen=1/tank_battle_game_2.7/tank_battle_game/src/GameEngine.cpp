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
 * Sets up initial state for all game entities.
 */
void GameEngine::initialize() {
    tank_ = new Tank();
    projectile_ = new Projectile();
    score_ = new Score();
}

/**
 * @brief Update game state
 * 
 * Handles the update cycle for all active game entities.
 */
void GameEngine::update() {
    if (tank_ != nullptr) {
        tank_->move();
    }
    
    if (projectile_ != nullptr && projectile_->check_collision()) {
        score_->update(100);
    }
    
    if (projectile_ != nullptr) {
        projectile_->move();
    }
}

/**
 * @brief Handle collisions
 * 
 * Checks for and processes collisions between game entities.
 */
void GameEngine::handle_collisions() {
    // Placeholder for collision handling logic
    // In a real implementation, this would check for collisions between
    // tank/projectile and update game state accordingly
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the overall game execution flow,
 * including tank movement, projectile updates, and collision detection.
 */
void GameEngine::run() {
    // Main game loop
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game ticks for demo
        update();
        handle_collisions();
    }
}