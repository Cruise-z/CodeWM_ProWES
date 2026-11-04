#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with their default settings.
 */
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map())
    , rules_(Rules())
    , is_running_(true) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes:
 * - Processing user input
 * - Updating game state
 * - Rendering the game world
 * - Checking game over conditions
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
    
    while (is_running_) {
        // Process user input (placeholder for actual input handling)
        // In a real implementation, this would handle keyboard input
        
        // Move the snake
        // In a real implementation, this would get input from user
        snake_.move({0, 1}); // Move down as placeholder
        
        // Update game state
        is_running_ = rules_.updateGameState(snake_, food_, map_);
        
        // Draw the game world
        map_.draw();
        
        // Display snake and food positions (for debugging)
        std::cout << "Snake head: (" << snake_.getPosition().first << ", " 
                  << snake_.getPosition().second << ")" << std::endl;
        std::cout << "Food position: (" << food_.getPosition().first << ", " 
                  << food_.getPosition().second << ")" << std::endl;
        
        // Small delay to slow down the game loop for visibility
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(500);  // Windows sleep
        #else
            usleep(500000);  // Unix/Linux sleep in microseconds
        #endif
    }
}