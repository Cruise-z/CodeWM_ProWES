#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()),
      is_running_(true) {
}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles
 * updating game state, processing input, and rendering the game.
 */
void Game::run() {
    // Initialize game state
    food_->generate();
    
    // Main game loop
    while (is_running_) {
        // Process input (placeholder - in a real implementation this would handle user input)
        
        // Update game state
        snake_->move();
        
        // Check game rules
        is_running_ = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Draw the game (placeholder - in a real implementation this would render the game)
        map_->draw();
        
        // Simple delay to control game speed (placeholder - in a real implementation this would be more sophisticated)
        // In a real implementation, we might use sleep or a game timer
    }
    
    // Cleanup resources
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}