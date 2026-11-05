#include "Game.h"
#include <iostream>
#include <chrono>
#include <thread>

Game::Game() : snake_(), food_(), map_(kDefaultWidth, kDefaultHeight), rules_() {}

void Game::run() {
    // Initialize game state
    GameState current_state = GameState::PLAYING;
    
    // Generate initial food
    food_.generate();
    
    // Main game loop
    while (current_state == GameState::PLAYING) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Get user input (simplified for this example)
        // In a real implementation, you would handle actual input
        std::cout << "Use WASD to control the snake. Press Q to quit.\n";
        
        // Simulate game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Move the snake
        snake_.move(Direction::RIGHT); // Simplified - in reality this would be based on input
        
        // Check for collisions
        bool has_collided = rules_.check_collision(
            snake_.get_position(), 
            map_.get_width(), 
            map_.get_height()
        );
        
        // Check if snake ate food
        bool has_eaten_food = rules_.check_food_consumption(
            food_.get_position(), 
            snake_.get_position()
        );
        
        // Update game state
        current_state = rules_.update_game_state(current_state, has_collided, has_eaten_food);
        
        // If snake ate food, grow it and generate new food
        if (has_eaten_food) {
            snake_.grow();
            food_.consume(); // Remove the eaten food
            food_.generate(); // Generate new food
        }
    }
    
    // Game over screen
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    std::cout << "Game Over! Final score: " << snake_.get_length() << std::endl;
}