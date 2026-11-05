#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game lifecycle including:
 * - Processing input
 * - Updating game state
 * - Rendering the game
 * - Checking for game over conditions
 */
void Game::run() {
    // Initialize game state
    snake_->setPosition({10, 10});  // Start snake in center
    food_->generate({15, 15});      // Place initial food
    
    bool gameRunning = true;
    while (gameRunning) {
        // In a real implementation, this would process input, update state,
        // render the game, and check for game over conditions
        
        // For this simplified version, we'll just demonstrate the orchestration
        std::cout << "Game running..." << std::endl;
        
        // Move snake
        snake_->move();
        
        // Check for food consumption
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();
            food_->consume();
            // Generate new food at random location
            food_->generate({5, 5});  // Simplified for this example
        }
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            gameRunning = false;
            std::cout << "Game Over! Collision detected." << std::endl;
        }
        
        // Update game state
        gameRunning = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Simple delay to simulate game loop timing
        // In a real implementation, this would be replaced with proper timing
        // For testing purposes, we'll break after a few iterations
        static int iterations = 0;
        if (++iterations > 5) {
            gameRunning = false;
        }
    }
    
    // Clean up dynamically allocated memory
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}