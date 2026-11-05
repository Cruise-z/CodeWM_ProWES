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
    // Initialize game components
    food_.generate(map_, snake_);
}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the flow of the game, including updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 */
void Game::run() {
    bool game_running = true;
    
    while (game_running) {
        // Draw the current game state
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for collisions with boundaries
        if (rules_.check_boundary_collision(snake_, map_)) {
            game_running = false;
            break;
        }
        
        // Check for self-collision
        if (rules_.check_self_collision(snake_)) {
            game_running = false;
            break;
        }
        
        // Check if food was consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_, snake_);
        }
        
        // Update game state
        game_running = rules_.update_game_state(snake_, food_, map_);
        
        // Small delay to control game speed (could be replaced with actual timing)
        // For simplicity in this basic implementation, we'll just use a simple pause
        // In a real implementation, you might want to use sleep or a timer
        #ifdef _WIN32
            Sleep(100); // Windows
        #else
            usleep(100000); // Linux/Mac
        #endif
    }
    
    std::cout << "Game Over!" << std::endl;
}