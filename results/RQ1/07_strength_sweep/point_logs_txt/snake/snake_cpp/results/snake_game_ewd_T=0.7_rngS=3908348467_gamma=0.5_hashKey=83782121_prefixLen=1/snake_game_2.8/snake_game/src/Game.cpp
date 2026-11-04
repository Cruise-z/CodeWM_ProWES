#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with their default settings.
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
 * This method controls the flow of the game, including updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 */
void Game::run() {
    bool game_over = false;
    int score = 0;
    
    // Initialize food position
    food_.generate(map_, snake_);
    
    while (!game_over) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        
        // Update game state
        rules_.update_game_state(snake_, food_, map_, game_over, score);
        
        // Move the snake
        snake_.move();
        
        // Generate new food if needed
        if (!food_.is_active()) {
            food_.generate(map_, snake_);
        }
        
        // Small delay to control game speed
        // In a real implementation, this would use proper timing
        for (volatile int i = 0; i < 10000000; ++i) {}
    }
    
    std::cout << "Game Over! Final Score: " << score << std::endl;
}