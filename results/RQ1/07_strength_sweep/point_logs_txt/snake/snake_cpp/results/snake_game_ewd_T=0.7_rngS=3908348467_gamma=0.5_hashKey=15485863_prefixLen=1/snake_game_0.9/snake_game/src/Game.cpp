#include "Game.h"
#include <iostream>

Game::Game() {
    // Initialize game components
    // The constructor relies on default constructors of Snake, Food, Map, and Rules
}

void Game::run() {
    // Main game loop
    bool gameRunning = true;
    
    while (gameRunning) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map.draw();
        
        // Process input (simplified - in a real implementation this would handle user input)
        // For this exercise, we'll just move the snake automatically
        
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (Rules::checkCollision(snake, map)) {
            gameRunning = false;
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (Rules::checkFoodConsumption(snake, food)) {
            snake.grow();
            food.generate(map, snake.getBody());
        }
        
        // Update game state
        Rules::updateGameState(snake, food, map);
        
        // Small delay to control game speed (platform dependent)
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}