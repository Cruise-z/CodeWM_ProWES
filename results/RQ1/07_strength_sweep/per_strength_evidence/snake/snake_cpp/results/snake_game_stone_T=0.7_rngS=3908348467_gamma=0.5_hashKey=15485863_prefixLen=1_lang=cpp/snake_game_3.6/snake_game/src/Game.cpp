#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
    // Initialize the game components with default settings
    // The constructor initializes the snake at default position,
    // generates initial food, and sets up the map with default size
}

void Game::run() {
    // Run the main game loop
    // In a real implementation, this would contain a loop that:
    // 1. Processes input
    // 2. Updates game state
    // 3. Renders the game
    // 4. Checks for game over conditions
    
    // For now, we'll demonstrate the basic orchestration
    // by showing how components interact
    
    // Example of basic orchestration:
    // 1. Generate initial food
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // 2. Draw the initial state
    map_.draw();
    
    // 3. Check initial state
    if (rules_.checkCollision(snake_, map_)) {
        std::cout << "Game Over: Collision detected!" << std::endl;
        return;
    }
    
    // 4. Check food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
        snake_.grow();
        food_.consume();
        food_.generate(map_.getWidth(), map_.getHeight());
    }
    
    // 5. Move the snake
    snake_.move(Direction::RIGHT);
    
    // 6. Update game state
    rules_.updateGameState(snake_, food_, map_);
}