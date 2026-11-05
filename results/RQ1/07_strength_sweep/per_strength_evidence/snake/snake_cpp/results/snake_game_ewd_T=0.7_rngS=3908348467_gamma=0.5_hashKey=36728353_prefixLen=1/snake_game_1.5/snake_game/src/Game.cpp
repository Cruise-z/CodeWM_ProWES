#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

// Constructor implementation
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map(20, 20))
    , rules_(Rules()) {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
}

// Run method implementation
void Game::run() {
    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the map
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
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
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 10000000; ++i) {}
    }
}