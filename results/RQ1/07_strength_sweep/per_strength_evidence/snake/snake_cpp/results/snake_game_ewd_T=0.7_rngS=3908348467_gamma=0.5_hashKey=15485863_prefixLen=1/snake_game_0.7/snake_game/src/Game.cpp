#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

// Constructor implementation
Game::Game()
    : snake_(Snake()),
      food_(Food()),
      map_(Map()),
      rules_(Rules()) {}

// Run method implementation
void Game::run() {
    // Initialize game components
    bool game_over = false;
    
    // Generate initial food
    food_.generate(
        snake_.getHeadPosition(),
        snake_.getBodyPositions(),
        map_.getWidth(),
        map_.getHeight()
    );
    
    // Main game loop
    while (!game_over) {
        // Draw the current state
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(
                snake_.getHeadPosition(),
                snake_.getBodyPositions(),
                map_.getWidth(),
                map_.getHeight()
            );
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_, game_over);
        
        // Small delay to control game speed (can be removed for headless mode)
        #ifdef _WIN32
            Sleep(100);  // Windows sleep
        #else
            usleep(100000);  // Unix sleep (microseconds)
        #endif
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}