#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 * 
 * Initializes pointers to game entities. Note that these are
 * not owned by the GameEngine and should be managed elsewhere.
 */
GameEngine::GameEngine() : tank(nullptr), projectile(nullptr), score(nullptr) {}

/**
 * @brief Destroy the GameEngine object
 * 
 * Cleans up any allocated resources if necessary.
 */
GameEngine::~GameEngine() {
    // Note: The GameEngine does not own the tank, projectile, or score objects
    // so we don't delete them here. Ownership is expected to be managed externally.
}

/**
 * @brief Run the main game loop
 * 
 * Executes the primary game logic including:
 * - Updating tank position
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating score
 */
void GameEngine::run() {
    // Initialize game entities if they haven't been initialized yet
    if (tank == nullptr) {
        tank = new Tank();
    }
    if (projectile == nullptr) {
        projectile = new Projectile();
    }
    if (score == nullptr) {
        score = new Score();
    }

    // Main game loop
    while (true) {
        // Update tank position
        tank->move();
        
        // Handle tank firing
        tank->fire();
        
        // Move projectile
        projectile->move();
        
        // Check for collisions
        projectile->check_collision();
        
        // Update score (this would typically be called when a collision occurs)
        // For this simple implementation, we'll just call it once per loop
        score->update();
        
        // Break condition for demo purposes - in a real game this would be more complex
        break;
    }
}