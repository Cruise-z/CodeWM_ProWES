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
    // Generate initial food
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // Main game loop
    while (is_running_) {
        // In a real implementation, this would process user input
        // For now, we'll just move the snake forward
        
        // Move the snake
        snake_.move({0, 1}); // Move down for demonstration
        
        // Update game state
        is_running_ = rules_.updateGameState(snake_, food_, map_);
        
        // Draw the game world
        map_.draw();
        
        // Display snake and food positions for debugging
        std::cout << "Snake head position: (" 
                  << snake_.getPosition().first << ", " 
                  << snake_.getPosition().second << ")\n";
        std::cout << "Food position: (" 
                  << food_.getPosition().first << ", " 
                  << food_.getPosition().second << ")\n";
        std::cout << "Snake length: " << snake_.getLength() << "\n\n";
        
        // Simple delay to slow down the game for visibility
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}