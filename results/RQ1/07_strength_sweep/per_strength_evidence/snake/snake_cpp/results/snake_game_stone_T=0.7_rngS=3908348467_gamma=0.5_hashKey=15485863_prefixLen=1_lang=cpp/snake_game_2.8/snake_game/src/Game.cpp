#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 */
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map())
    , rules_(Rules()) {
    // Initialize the game components
    // The snake starts at the center of the map
    snake_.setDirection({1, 0}); // Start moving right
}

/**
 * @brief Runs the main game loop.
 * 
 * This method initializes the game components and manages the game lifecycle,
 * including handling user input, updating game state, and rendering the game.
 */
void Game::run() {
    // Generate initial food
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // Main game loop
    bool gameRunning = true;
    while (gameRunning) {
        // Draw the current state of the game
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            gameRunning = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Consume the food
            food_.consume();
            
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Simple delay to control game speed (for demonstration purposes)
        // In a real implementation, this would be replaced with proper timing
        // such as using std::this_thread::sleep_for or similar
        // std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}