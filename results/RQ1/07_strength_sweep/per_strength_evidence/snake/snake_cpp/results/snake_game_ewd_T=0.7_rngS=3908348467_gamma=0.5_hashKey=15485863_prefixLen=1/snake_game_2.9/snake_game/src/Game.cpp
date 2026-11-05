#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : snake_(new Snake()), food_(new Food()), map_(new Map()), rules_(new Rules()) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles
 * snake movement, food generation, collision detection, and
 * game state updates.
 */
void Game::run() {
    bool game_over = false;
    
    // Initialize food position
    food_->generate(*snake_, map_->getWidth(), map_->getHeight());
    
    while (!game_over) {
        // Draw the game state
        map_->draw();
        
        // Display current snake position
        std::cout << "Snake head position: (" 
                  << snake_->getPosition().x << ", " 
                  << snake_->getPosition().y << ")" << std::endl;
        
        // Display current food position
        auto food_pos = food_->getPosition();
        std::cout << "Food position: (" 
                  << food_pos.first << ", " 
                  << food_pos.second << ")" << std::endl;
        
        // Update game state
        game_over = !rules_->updateGameState(*snake_, *food_, *map_, game_over);
        
        // Simple delay for demonstration purposes
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(500);
        #else
            usleep(500000); // 0.5 seconds
        #endif
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}