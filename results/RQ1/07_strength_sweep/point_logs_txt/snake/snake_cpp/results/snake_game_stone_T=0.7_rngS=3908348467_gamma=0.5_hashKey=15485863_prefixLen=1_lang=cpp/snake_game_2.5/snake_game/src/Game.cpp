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
    
    // Initial setup
    food.generate();  // Generate initial food
    bool game_over = false;
    
    // Main game loop
    while (!game_over) {
        // In a real implementation, this would handle input, update game state,
        // and render the game. For this simplified version, we'll just demonstrate
        // the coordination between components.
        
        // Move snake
        snake.move();
        
        // Check for collisions
        if (rules.checkBoundaryCollision(snake, map) || 
            rules.checkSelfCollision(snake)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules.checkFoodConsumption(snake, food)) {
            snake.grow();
            food.consume();
            food.generate();  // Generate new food after consumption
        }
        
        // Update game state
        rules.updateGameState(snake, food, map, game_over);
        
        // In a real implementation, this would draw the game state
        map.draw();
        
        // Simple delay to control game speed (not needed in headless mode)
        // usleep(100000); // 100ms delay
        
        // Break condition for demo purposes
        // In a real game, this would be replaced by proper game loop control
        break;
    }
    
    // Game over handling
    std::cout << "Game Over!" << std::endl;
}