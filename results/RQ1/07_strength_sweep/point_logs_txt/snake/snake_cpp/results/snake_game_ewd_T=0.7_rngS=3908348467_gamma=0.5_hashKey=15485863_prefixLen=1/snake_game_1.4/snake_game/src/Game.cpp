#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 */
Game::Game()
    : snake_(Snake()),
      food_(Food()),
      map_(Map(10, 10)),  // Default map size
      rules_(Rules()) {
}

/**
 * @brief Runs the main game loop.
 */
void Game::run() {
    // Initialize game components
    food_.Generate(map_.GetWidth(), map_.GetHeight());
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.Draw();
        
        // Process user input (simplified for this example)
        // In a real implementation, this would handle keyboard input
        
        // Move the snake
        snake_.Move({0, 1}); // Move down for demonstration
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_running = false;
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            food_.Generate(map_.GetWidth(), map_.GetHeight());
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this would use proper timing
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}