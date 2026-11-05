#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 */
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map())
    , rules_(Rules()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method initializes the game components and manages the game lifecycle,
 * including handling user input, updating game state, and rendering the game.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // Main game loop
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        
        // Update game state
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            game_running = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        usleep(500000); // 0.5 seconds
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}