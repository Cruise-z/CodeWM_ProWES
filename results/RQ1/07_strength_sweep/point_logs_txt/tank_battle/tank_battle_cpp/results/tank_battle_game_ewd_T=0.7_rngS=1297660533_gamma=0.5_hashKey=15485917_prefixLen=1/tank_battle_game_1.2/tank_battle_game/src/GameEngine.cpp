#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() : tank(new Tank()), projectile(new Projectile()), score(new Score()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank;
    delete projectile;
    delete score;
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling appropriate methods
 * on the tank, projectile, and score components
 */
void GameEngine::run() {
    // Move the tank
    tank->move();
    
    // Fire a projectile from the tank
    tank->fire();
    
    // Move the projectile
    projectile->move();
    
    // Check for collisions
    if (projectile->check_collision()) {
        // Update score when projectile hits target
        score->update(100);
    }
}