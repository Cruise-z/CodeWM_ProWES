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
    , map_(Map(20, 20))
    , rules_(Rules())
    , is_running_(true) {
}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles
 * updating game state, processing input, and rendering the game.
 */
void Game::run() {
    // Initialize game components
    food_.generate(snake_, map_.getWidth(), map_.getHeight());
    
    while (is_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_.draw();
        
        // Draw the snake and food (simplified for this example)
        // In a real implementation, this would involve more complex rendering
        
        // Process user input (simplified - in reality would handle key presses)
        // For demo purposes, we'll just move the snake right
        snake_.move(Direction::RIGHT);
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Check for collisions or game over conditions
        if (rules_.checkCollision(snake_, map_)) {
            is_running_ = false;
        }
        
        // Check if food was consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(snake_, map_.getWidth(), map_.getHeight());
        }
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
    
    // Display game over message
    std::cout << "Game Over!" << std::endl;
}