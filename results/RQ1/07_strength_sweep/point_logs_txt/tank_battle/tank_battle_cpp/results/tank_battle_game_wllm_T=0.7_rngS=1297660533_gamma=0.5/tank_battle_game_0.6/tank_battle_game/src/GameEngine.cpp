#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main loop
 * until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move(0, 0);
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    while (true) {
        // Move tank
        tank_->move(10, 20);
        
        // Fire projectile
        projectile_ = tank_->fire();
        
        // Move projectile
        if (projectile_) {
            projectile_->move();
            
            // Check collision (simplified example)
            bool hit = projectile_->check_collision(10, 21);
            if (hit) {
                score_->update(100);
                break; // End game on hit for this example
            }
        }
        
        // Break condition for demo purposes
        break;
    }
}