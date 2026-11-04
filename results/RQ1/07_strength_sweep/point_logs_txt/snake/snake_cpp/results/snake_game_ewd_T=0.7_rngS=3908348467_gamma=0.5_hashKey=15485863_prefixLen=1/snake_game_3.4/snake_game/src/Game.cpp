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
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_->draw();
        snake_->getBody(); // This would normally draw the snake on the map
        // Note: In a real implementation, we'd need to properly draw the snake and food
        // This is a simplified version for demonstration purposes
        
        // Process user input to change snake direction (simplified)
        // In a real implementation, this would read actual input
        
        // Move the snake
        snake_->move(Direction::RIGHT); // Simplified - in reality this would depend on input
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            std::cout << "Game Over! Snake hit the boundary." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();
            food_->consume();
            food_->generate(*snake_, map_->getWidth(), map_->getHeight());
        }
        
        // Update game state
        if (!rules_->updateGameState(*snake_, *food_, *map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to control game speed (simplified)
        #ifdef _WIN32
            Sleep(100); // Windows sleep in milliseconds
        #else
            usleep(100000); // Linux sleep in microseconds
        #endif
    }
}