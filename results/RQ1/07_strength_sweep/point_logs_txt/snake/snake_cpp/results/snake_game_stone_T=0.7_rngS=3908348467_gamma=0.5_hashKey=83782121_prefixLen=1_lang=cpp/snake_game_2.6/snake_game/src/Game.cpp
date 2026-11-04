#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including snake, food, map, and rules.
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
 * Executes the game loop which handles input, updates game state,
 * checks collisions, and renders the game.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth() - 1, map_.getHeight() - 1);
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the map
        map_.draw();
        
        // Draw the snake and food (simplified for this example)
        std::cout << "Snake at (" << snake_.getX() << ", " << snake_.getY() << ")" << std::endl;
        std::cout << "Food at (" << food_.getX() << ", " << food_.getY() << ")" << std::endl;
        
        // For demonstration purposes, we'll just move the snake
        // In a real implementation, this would handle user input
        snake_.move(1, 0); // Move right
        
        // Update game state
        game_running = rules_.updateGameState(snake_, food_, map_);
        
        // Simple delay for demonstration
        #include <chrono>
        #include <thread>
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}