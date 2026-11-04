#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method manages the game lifecycle, including updating game state,
 * handling user input, and rendering the game.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move();
    
    // Example of tank firing and projectile creation
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        projectile_->move();
        if (projectile_->check_collision()) {
            score_->update();
        }
    }
}