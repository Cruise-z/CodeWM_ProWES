#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine()
    : tank_(Tank())
    , projectile_(Projectile(0, 0))
    , score_(Score()) {
}

/**
 * @brief Run the main game loop.
 * 
 * This method starts the game execution and manages the flow
 * of the game until termination.
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just simulate a simple interaction
    
    // Move the tank
    tank_.move(1, 1);
    
    // Create a projectile at the tank's position
    auto tank_pos = tank_.get_position();
    projectile_ = Projectile(tank_pos.first, tank_pos.second);
    
    // Move the projectile
    projectile_.move(2, 2);
    
    // Check for collision (simulated)
    auto proj_pos = projectile_.get_position();
    bool hit = projectile_.check_collision(proj_pos.first, proj_pos.second);
    
    // Update score if hit
    if (hit) {
        score_.update(10);
    }
}