#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map())
    , rules_(Rules()) {
}

void Game::run() {
    // Initialize game state
    snake_.setPosition(10, 10);  // Set initial snake position
    food_.generate(map_.getWidth(), map_.getHeight());  // Generate initial food
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        
        // Move the snake (example: move right)
        snake_.move(1, 0);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            game_running = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        game_running = rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        #include <chrono>
        #include <thread>
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over!" << std::endl;
}