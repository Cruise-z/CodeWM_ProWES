#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with default values.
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
 * Executes the game loop which includes:
 * - Processing user input
 * - Updating game state
 * - Rendering the game
 * - Checking for game over conditions
 */
void Game::run() {
    // Initialize game components
    snake_.SetPosition({10, 10});  // Set initial snake position
    food_.Generate(map_.GetWidth(), map_.GetHeight());  // Generate initial food
    
    bool game_over = false;
    
    while (!game_over) {
        // In a real implementation, this would handle user input
        // For now, we'll simulate simple movement
        
        // Move the snake
        snake_.Move(Direction::RIGHT);
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            // Consume the food
            food_.Consume();
            
            // Generate new food
            food_.Generate(map_.GetWidth(), map_.GetHeight());
        }
        
        // Draw the game state (for demonstration purposes)
        map_.Draw();
        std::cout << "Snake length: " << snake_.GetLength() << std::endl;
        
        // Simple delay to visualize the game
        // In a real implementation, this would be replaced with proper timing
        for (int i = 0; i < 100000000; ++i) {
            // Busy wait for visualization
        }
    }
    
    std::cout << "Game Over!" << std::endl;
}