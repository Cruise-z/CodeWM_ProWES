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
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()),
      game_running_(true) {
}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the flow of the game, calling
 * necessary updates and rendering functions.
 */
void Game::run() {
    // Initialize game state
    food_->generate(5, 5);  // Place initial food at a fixed position
    
    while (game_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the map
        map_->draw();
        
        // Draw the snake and food (simplified representation)
        std::cout << "Snake at (" << snake_->getX() << ", " << snake_->getY() << ")" << std::endl;
        std::cout << "Food at (" << food_->getX() << ", " << food_->getY() << ")" << std::endl;
        
        // Process game rules
        game_running_ = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Simple input handling (for demo purposes)
        std::cout << "Press 'w', 'a', 's', 'd' to move, 'q' to quit: ";
        char input;
        std::cin.get(input);
        
        switch (input) {
            case 'w':
                snake_->move(0, -1);
                break;
            case 's':
                snake_->move(0, 1);
                break;
            case 'a':
                snake_->move(-1, 0);
                break;
            case 'd':
                snake_->move(1, 0);
                break;
            case 'q':
                game_running_ = false;
                break;
            default:
                // Ignore invalid inputs
                break;
        }
    }
}