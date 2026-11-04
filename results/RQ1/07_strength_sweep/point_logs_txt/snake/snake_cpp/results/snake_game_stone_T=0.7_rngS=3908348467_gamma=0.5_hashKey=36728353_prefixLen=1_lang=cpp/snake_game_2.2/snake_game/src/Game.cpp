#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
    // Initialize food at a random position
    food_.generate(map_.getWidth(), map_.getHeight());
}

void Game::run() {
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_.draw();
        
        // Draw the snake
        std::cout << "Snake position: (" << snake_.getPosition().first 
                  << ", " << snake_.getPosition().second << ")" << std::endl;
        
        // Draw the food
        std::cout << "Food position: (" << food_.getPosition().first 
                  << ", " << food_.getPosition().second << ")" << std::endl;
        
        // Process user input (simplified for this example)
        std::cout << "Use WASD to move, Q to quit: ";
        char input;
        std::cin >> input;
        
        // Handle input
        switch (input) {
            case 'w':
            case 'W':
                snake_.move({0, -1});
                break;
            case 's':
            case 'S':
                snake_.move({0, 1});
                break;
            case 'a':
            case 'A':
                snake_.move({-1, 0});
                break;
            case 'd':
            case 'D':
                snake_.move({1, 0});
                break;
            case 'q':
            case 'Q':
                return; // Quit game
            default:
                break;
        }
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake hit the wall." << std::endl;
            return;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            return;
        }
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
}