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
    , rules_(Rules())
    , is_running_(true) {
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game and runs the main game loop
 * until the game ends.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_);
    
    // Main game loop
    while (is_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.draw(); // Assuming Snake has a draw method
        food_.draw();  // Assuming Food has a draw method
        
        // Get user input for snake direction (simplified for this example)
        // In a real implementation, this would handle actual input
        Direction input_direction = Direction::RIGHT;
        
        // Move snake
        snake_.move(input_direction);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(100); // Windows sleep in milliseconds
        #else
            usleep(100000); // Linux sleep in microseconds
        #endif
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}