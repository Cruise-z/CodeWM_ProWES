#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map())
    , rules_(Rules()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling appropriate methods
 * on game components in the correct sequence.
 */
void Game::run() {
    // Initialize game state
    food_.generate(5, 5);  // Place initial food at a fixed position
    
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Draw the game state
        map_.draw();
        
        // Move the snake (for demo purposes, hardcoded movement)
        snake_.move(1, 0);  // Move right
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food at random position
            food_.generate(10, 10);  // Placeholder for random position logic
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to make the game visible
        // In a real implementation, this might be replaced with actual timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}