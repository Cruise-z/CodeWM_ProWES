#include "Game.h"
#include <iostream>

Game::Game() 
    : snake_(),
      food_(),
      map_(10, 10),
      rules_() {
}

Game::~Game() = default;

void Game::run() {
    // Initialize game state
    snake_.setPosition(5, 5);
    food_.generate(map_.getWidth(), map_.getHeight());
    
    bool gameRunning = true;
    
    while (gameRunning) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.draw();
        food_.draw();
        
        // Process user input (simplified for this example)
        char input;
        std::cout << "Enter direction (w/a/s/d) or q to quit: ";
        std::cin >> input;
        
        switch (input) {
            case 'w':
                snake_.move(0, -1);
                break;
            case 's':
                snake_.move(0, 1);
                break;
            case 'a':
                snake_.move(-1, 0);
                break;
            case 'd':
                snake_.move(1, 0);
                break;
            case 'q':
                gameRunning = false;
                break;
            default:
                break;
        }
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            gameRunning = false;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
    }
}