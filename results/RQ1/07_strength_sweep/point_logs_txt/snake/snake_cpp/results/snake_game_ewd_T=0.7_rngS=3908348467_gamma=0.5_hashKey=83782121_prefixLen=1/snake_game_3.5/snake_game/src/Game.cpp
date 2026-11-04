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
    // Initialize food position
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
        
        // Small delay to make the game visible
        // In a real implementation, this might be replaced with actual timing
        // For now, we'll just print a simple indicator
        std::cout << "Snake length: " << snake_.get_length() << "\n";
    }
    
    std::cout << "Game Over!\n";
}