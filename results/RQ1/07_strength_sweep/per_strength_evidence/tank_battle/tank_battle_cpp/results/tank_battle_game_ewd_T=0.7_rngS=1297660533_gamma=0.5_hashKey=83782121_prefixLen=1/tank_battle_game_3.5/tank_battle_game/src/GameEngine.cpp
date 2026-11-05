#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {}

/**
 * @brief Destroys the GameEngine instance
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Runs the main game loop
 * 
 * This method controls the flow of the game, including updating
 * game state, handling user input, and rendering (if applicable).
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real game, this would contain more complex logic
    // including input handling, rendering, and timing
    
    // Initialize game state
    tank_->move();
    tank_->fire();
    
    // Process projectile
    projectile_->move();
    if (projectile_->check_collision()) {
        score_->update();
    }
}