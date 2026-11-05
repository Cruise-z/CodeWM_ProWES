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
      map_(Map(20, 20)),
      rules_(Rules()) {
}

/**
 * @brief Runs the main game loop.
 */
void Game::run() {
    // Initialize game state
    food_.Generate(Position(10, 10));  // Place initial food
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.Draw();
        snake_.Draw();
        food_.Draw();
        
        // Process input (simplified for this example)
        // In a real implementation, this would handle user input
        
        // Update game state
        game_running = rules_.UpdateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this might use a timer
        #ifdef _WIN32
            Sleep(100);  // Windows sleep in milliseconds
        #else
            usleep(100000);  // Linux sleep in microseconds
        #endif
    }
    
    std::cout << "Game Over!" << std::endl;
}