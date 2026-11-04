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
      rules_(new Rules()) {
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
    food_->generate(*map_);
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_->draw();
        
        // Move the snake
        snake_->move(Direction::RIGHT); // Default movement, in a real game this would be controlled by input
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();
            food_->consume();
            food_->generate(*map_);
        }
        
        // Update game state
        if (!rules_->updateGameState(*snake_, *food_, *map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
}