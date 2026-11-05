#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile(0.0f, 0.0f)),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the primary game loop
 * which handles updates, rendering, and game logic processing.
 */
void GameEngine::run() {
    // In a more complex implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    auto fire_pos = tank_->fire();
    
    // Create a new projectile at the tank's position
    delete projectile_;
    projectile_ = new Projectile(fire_pos.x, fire_pos.y);
    
    // Move the projectile
    projectile_->move();
    
    // Check for collision
    bool hit = projectile_->check_collision(10.0f, 11.0f);
    
    // Update score if hit
    if (hit) {
        score_->update(100);
    }
    
    // Cleanup
    delete tank_;
    delete projectile_;
    delete score_;
}