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
    , rules_(Rules()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling appropriate methods
 * on game components in the correct sequence.
 */
void Game::run() {
    // Initialize game state
    snake_.setPosition(10, 10);  // Place snake at center of map
    food_.generate(5, 5);        // Place initial food at fixed position
    
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Draw the game state
        map_.draw();
        
        // Move the snake (in a real game, this would come from input)
        snake_.move(1, 0);  // Move right for demo
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();  // Grow the snake
            // Generate new food at random position
            food_.generate(15, 15);  // For demo purposes, place at fixed position
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // For demo purposes, add a small delay
        // In a real game, this would be handled by a game loop timer
        #ifdef _WIN32
            Sleep(500);  // Windows sleep
        #else
            usleep(500000);  // Linux sleep (microseconds)
        #endif
    }
}