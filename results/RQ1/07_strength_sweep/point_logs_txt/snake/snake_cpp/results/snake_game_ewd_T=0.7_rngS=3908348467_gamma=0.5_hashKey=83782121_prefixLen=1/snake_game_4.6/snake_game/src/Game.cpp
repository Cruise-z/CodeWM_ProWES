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
    food_.generate();  // Place initial food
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
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the current game state
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.check_boundary_collision(snake_, map_) || 
            rules_.check_self_collision(snake_)) {
            game_running = false;
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate();
        }
        
        // Update game state
        game_running = rules_.update_game_state(snake_, food_, map_);
        
        // Small delay to control game speed
        #include <chrono>
        #include <thread>
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}