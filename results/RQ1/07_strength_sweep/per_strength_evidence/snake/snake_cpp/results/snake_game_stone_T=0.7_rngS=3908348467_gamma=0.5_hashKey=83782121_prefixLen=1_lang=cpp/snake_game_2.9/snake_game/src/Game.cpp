#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map())
    , rules_(Rules()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the flow of the game, calling appropriate
 * methods on game components to update state and handle user input.
 */
void Game::run() {
    // Generate initial food
    food_.generate(map_.getWidth(), map_.getHeight());
    
    bool gameRunning = true;
    while (gameRunning) {
        // Draw the current state of the game
        map_.draw();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake hit the boundary or itself." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        gameRunning = rules_.updateGameState(snake_, food_, map_);
        
        // Simple input handling for demonstration purposes
        // In a real implementation, this would involve actual input handling
        std::cout << "Press Enter to continue...";
        std::cin.get();
    }
}