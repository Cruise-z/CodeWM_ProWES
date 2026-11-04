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
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()),
      is_running_(true) {
}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles
 * updating game state, processing input, and rendering the game.
 */
void Game::run() {
    // Initialize game components
    food_->generate(*snake_, map_->getWidth(), map_->getHeight());
    
    // Main game loop
    while (is_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_->draw();
        
        // Draw the snake and food
        // In a real implementation, this would involve actual rendering
        // For now, we'll just show a simple text representation
        
        // Process user input (simplified for this example)
        // In a real game, this would handle keyboard input
        
        // Update game state
        rules_->updateGameState(*snake_, *food_, *map_);
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();
            food_->consume();
            food_->generate(*snake_, map_->getWidth(), map_->getHeight());
        }
        
        // Simple delay to control game speed (platform dependent)
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
    std::cout << "Final score: " << snake_->getLength() - 1 << std::endl;
    
    // Clean up dynamically allocated memory
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}