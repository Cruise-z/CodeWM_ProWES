#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(map_),
      food_(map_),
      rules_(),
      is_game_over_(false) {
    // Initialize the game components
    // Snake starts at center of the map
    // Food is generated at a random position
}

void Game::run() {
    // Generate initial food
    food_.generate();
    
    while (!is_game_over_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Get user input (simplified for this example)
        // In a real implementation, this would handle actual input
        std::cout << "Use WASD to control the snake. Press Q to quit.\n";
        
        // Move the snake
        snake_.move(Direction::RIGHT); // Default movement, would be controlled by input in real game
        
        // Check for collisions
        is_game_over_ = Rules::check_wall_collision(snake_, map_) || 
                       Rules::check_self_collision(snake_, map_);
        
        // Check for food consumption
        if (Rules::check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.generate();
        }
        
        // Update game state
        Rules::update_game_state(snake_, food_, map_, is_game_over_);
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
    
    // Game over screen
    std::cout << "Game Over! Final score: " << snake_.get_length() << std::endl;
}