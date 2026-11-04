/*
 * GameEngine.cpp
 * 
 * Implementation of the GameEngine class that orchestrates the main game loop
 * and manages interactions between game entities.
 */

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * Run the main game loop
 * 
 * This method initializes the game state and runs the main loop
 * until the game ends. It handles tank movement, firing, projectile
 * movement, collision detection, and scoring updates.
 */
void GameEngine::run() {
    // Initialize game entities
    Tank tank;
    Projectile projectile;
    Score score;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, timing, and game state management
    tank.move();
    tank.fire();
    
    projectile.move();
    if (projectile.check_collision()) {
        score.update(100);  // Add points for hit
        score.increment_tanks_destroyed();
    }
}