#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine()
    : tank_(Tank())
    , projectile_(Projectile())
    , score_(Score()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the flow of the game, calling appropriate
 * methods on game entities to update their states and handle interactions.
 */
void GameEngine::run() {
    // Example game loop - in a real implementation this would be more complex
    // and likely involve a timer or event-driven system
    
    // Move tank
    tank_.move(5);
    
    // Fire projectile
    // In a real game, this might involve creating a new projectile instance
    // For now, we'll just move the existing one
    projectile_.move(10);
    
    // Check for collision
    if (projectile_.check_collision(tank_.get_position())) {
        score_.update(100);
    }
    
    // Update game state
    update();
}

/**
 * @brief Updates the game state.
 * 
 * This internal method handles the logic for updating all game entities
 * and checking for collisions or other game events.
 */
void GameEngine::update() {
    // In a more complex implementation, this would contain
    // more sophisticated game state management logic
    // For now, it's a placeholder that simply ensures
    // the game entities are in sync with each other
}