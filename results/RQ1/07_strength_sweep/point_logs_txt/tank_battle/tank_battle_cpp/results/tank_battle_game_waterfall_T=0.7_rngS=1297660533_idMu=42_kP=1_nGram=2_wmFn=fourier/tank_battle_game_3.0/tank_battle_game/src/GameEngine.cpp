#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Run the main game loop
 * 
 * This method controls the overall game flow by managing the tank,
 * projectile, and score entities.
 */
void GameEngine::run() {
    // Initialize game entities
    tank_.move();
    tank_.fire();
    
    // Simulate projectile movement and collision
    projectile_.move();
    if (projectile_.check_collision()) {
        score_.update();
    }
}