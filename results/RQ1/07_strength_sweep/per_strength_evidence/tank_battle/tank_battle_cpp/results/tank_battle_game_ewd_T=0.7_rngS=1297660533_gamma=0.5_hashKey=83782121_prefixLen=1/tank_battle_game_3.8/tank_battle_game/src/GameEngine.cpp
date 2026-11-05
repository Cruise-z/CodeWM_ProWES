#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {}

/**
 * @brief Destroys the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Runs the main game loop
 * 
 * This method initializes the game state and then runs the main game loop,
 * which continues until the game is explicitly stopped or ended.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move();
    tank_->fire();
    
    // Run main game loop
    while (true) {
        // Update game state
        tank_->move();
        projectile_->move();
        
        // Check for collisions
        if (projectile_->check_collision()) {
            score_->update();
            break; // For simplicity, end game after first collision
        }
    }
}