#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

void Game::run() {
    // Initialize game components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Set initial snake position
    snake.setPosition({10, 10});
    
    // Generate initial food
    food.generate({15, 15});
    
    // Main game loop
    while (rules.checkCollision(snake, map) == false) {
        // Move snake
        snake.move();
        
        // Check if food is consumed
        if (rules.checkFoodConsumption(snake, food)) {
            // Grow snake
            snake.grow();
            
            // Generate new food at random location
            // For simplicity, we'll place it at a fixed position
            // In a real implementation, this would be random
            food.consume();
            food.generate({20, 20});
        }
        
        // Update game state
        rules.updateGameState(snake, food, map);
        
        // Draw the map (in a real implementation, this would render the game)
        map.draw();
        
        // Small delay to slow down the game loop for visibility
        // In a real implementation, this would be handled by the game engine
        // For now, we'll just add a simple pause
        std::cout << "Snake position: (" << snake.getHeadPosition().first 
                  << ", " << snake.getHeadPosition().second << ")" << std::endl;
        std::cout << "Food position: (" << food.getPosition().first 
                  << ", " << food.getPosition().second << ")" << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game Over! Snake collided." << std::endl;
}