#include "Game.h"
#include <iostream>

Game::Game() {
    // Constructor initializes all game components
}

void Game::run() {
    // Main game loop
    while (!rules.isGameOver(snake, map)) {
        // Move the snake
        snake.move();
        
        // Check for food consumption
        if (rules.checkFoodConsumption(snake, food)) {
            // Grow the snake when food is consumed
            snake.grow();
            
            // Generate new food
            food.generate(snake, map.getDimensions().first, map.getDimensions().second);
        }
        
        // Check for collisions
        if (rules.checkCollision(snake, map)) {
            // Handle collision - game over
            break;
        }
        
        // Draw the game state
        map.draw();
        
        // Update game state
        rules.updateGameState(snake, food, map);
    }
    
    // Game over - display final score or message
    std::cout << "Game Over!" << std::endl;
}