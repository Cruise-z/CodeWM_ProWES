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
    , rules_(Rules()) {
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game components and runs the
 * main game loop until the game ends.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight(), snake_);
    
    // Main game loop
    while (rules_.isRunning()) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.draw();
        snake_.draw();
        food_.draw();
        
        // Get user input (simplified for this example)
        char input;
        std::cin.get(input);
        
        // Process user input
        Direction dir = Direction::UP; // Default direction
        switch (input) {
            case 'w': dir = Direction::UP; break;
            case 's': dir = Direction::DOWN; break;
            case 'a': dir = Direction::LEFT; break;
            case 'd': dir = Direction::RIGHT; break;
            default: break;
        }
        
        // Move snake
        snake_.move(dir);
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            rules_.setRunning(false);
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.getWidth(), map_.getHeight(), snake_);
        }
        
        // Small delay to control game speed
        usleep(500000); // 0.5 seconds
    }
}