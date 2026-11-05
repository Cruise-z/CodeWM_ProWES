#include "Game.h"
#include <iostream>

Game::Game() {
    // Initialize game components
    // Snake is initialized with the map dimensions
    // Food is initialized with the map
    // Rules are stateless, so no special initialization needed
}

void Game::run() {
    // Main game loop
    while (true) {
        // Draw the current state of the game
        map.draw();
        
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (Rules::checkCollision(snake, map)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (Rules::checkFoodConsumption(snake, food)) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map, snake.getBody());
        }
        
        // Update game state
        Rules::updateGameState(snake, food, map);
        
        // Simple delay to control game speed (can be replaced with proper timing)
        // In a real implementation, this might involve sleep or frame rate control
        // For now, we'll just continue the loop without delay for simplicity
    }
}