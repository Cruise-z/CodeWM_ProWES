#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(Snake())
    , food_(Food())
    , map_(Map(20, 20))
    , rules_(Rules())
    , is_running_(true) {
}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles
 * updating game state, processing input, and rendering the game.
 */
void Game::run() {
    // Initialize game components
    food_.generate(snake_, map_.getWidth(), map_.getHeight());
    
    while (is_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_.draw();
        
        // Draw the snake and food
        // In a real implementation, this would involve drawing the snake and food
        // on the map, but for now we'll just show a simple message
        std::cout << "Snake length: " << snake_.getLength() << std::endl;
        std::cout << "Use WASD to move, Q to quit" << std::endl;
        
        // Process user input (simplified for this example)
        char input;
        std::cin.get(input);
        
        // Handle input
        switch (input) {
            case 'w':
            case 'W':
                snake_.move(Direction::UP);
                break;
            case 's':
            case 'S':
                snake_.move(Direction::DOWN);
                break;
            case 'a':
            case 'A':
                snake_.move(Direction::LEFT);
                break;
            case 'd':
            case 'D':
                snake_.move(Direction::RIGHT);
                break;
            case 'q':
            case 'Q':
                is_running_ = false;
                break;
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            is_running_ = false;
            std::cout << "Game Over!" << std::endl;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(snake_, map_.getWidth(), map_.getHeight());
        }
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(100);
        #else
            usleep(100000); // 100ms delay
        #endif
    }
}