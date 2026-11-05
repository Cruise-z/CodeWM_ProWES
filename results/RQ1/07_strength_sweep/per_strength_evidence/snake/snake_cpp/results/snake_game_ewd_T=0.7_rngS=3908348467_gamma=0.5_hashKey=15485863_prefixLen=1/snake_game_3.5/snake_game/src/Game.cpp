#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : snake_(new Snake()), food_(new Food()), map_(new Map()), rules_(new Rules()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles
 * snake movement, food generation, collision detection, and
 * game state updates.
 */
void Game::run() {
    // Initialize game state
    food_->generate(*snake_, map_->getWidth(), map_->getHeight());
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_->draw();
        snake_->getBody(); // This might be used for drawing the snake
        
        // Process user input (simplified for this example)
        // In a real implementation, this would handle actual input
        
        // Move the snake
        snake_->move(Direction::RIGHT); // Default movement, in reality this would be controlled by input
        
        // Check for collisions
        game_running = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Generate new food if needed
        if (food_->isConsumed()) {
            food_->generate(*snake_, map_->getWidth(), map_->getHeight());
        }
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(100); // Windows sleep in milliseconds
        #else
            usleep(100000); // Linux sleep in microseconds
        #endif
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}