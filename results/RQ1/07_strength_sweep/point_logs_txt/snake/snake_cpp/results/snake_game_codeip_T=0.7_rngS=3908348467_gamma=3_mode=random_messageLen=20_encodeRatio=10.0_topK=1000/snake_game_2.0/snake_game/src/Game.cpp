#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_({5, 5}, 3),  // Start snake at center with length 3
      food_({10, 10}),     // Initial food position
      map_(20, 20),        // 20x20 game map
      rules_()             // Rules engine
{
}

void Game::run() {
    std::cout << "Starting Snake Game...\n";
    std::cout << "Use WASD keys to control the snake.\n";
    std::cout << "Press Q to quit.\n\n";

    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif

        // Draw the game state
        map_.draw();
        snake_.draw();
        food_.draw();

        // Check for collisions
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over!\n";
            break;
        }

        // Check if food is consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(map_);
        }

        // Move the snake
        snake_.move(Direction::RIGHT);  // Default movement

        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}