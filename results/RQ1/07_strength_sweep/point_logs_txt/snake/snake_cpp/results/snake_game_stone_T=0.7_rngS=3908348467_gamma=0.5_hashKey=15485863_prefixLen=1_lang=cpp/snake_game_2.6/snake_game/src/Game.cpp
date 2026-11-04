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
    , map_(Map(20, 20))
    , rules_(Rules()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method initializes the game components and manages the game lifecycle,
 * including handling user input, updating game state, and rendering the game.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // Simple game loop - in a real implementation, this would handle input, 
    // update game state, and render more frequently
    std::cout << "Starting game..." << std::endl;
    
    // In a real game, we would have a loop here that:
    // 1. Handles user input
    // 2. Updates game state
    // 3. Renders the game
    // 4. Checks for game over conditions
    
    // For now, we'll simulate a simple run
    snake_.move();
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
        std::cout << "Game Over!" << std::endl;
        return;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
        snake_.grow();
        food_.consume();
        food_.generate(map_.getWidth(), map_.getHeight());
    }
    
    // Update game state
    rules_.updateGameState(snake_, food_, map_);
    
    // Draw the game
    map_.draw();
    
    std::cout << "Game ended." << std::endl;
}