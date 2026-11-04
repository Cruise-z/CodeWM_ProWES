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
        
        // Get user input (simplified - in a real implementation this would handle actual input)
        char input;
        std::cout << "Enter direction (w/a/s/d): ";
        std::cin.get(input);
        
        // Process input and update game state
        switch (input) {
            case 'w':
                snake_.move(Direction::UP);
                break;
            case 'a':
                snake_.move(Direction::LEFT);
                break;
            case 's':
                snake_.move(Direction::DOWN);
                break;
            case 'd':
                snake_.move(Direction::RIGHT);
                break;
            default:
                // Invalid input, continue with current direction
                break;
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        usleep(500000); // 0.5 seconds
    }
}