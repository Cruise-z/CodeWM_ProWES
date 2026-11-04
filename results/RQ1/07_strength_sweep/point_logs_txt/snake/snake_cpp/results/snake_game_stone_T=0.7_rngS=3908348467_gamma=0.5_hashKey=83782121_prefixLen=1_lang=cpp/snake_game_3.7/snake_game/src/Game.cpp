#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>
#include <chrono>
#include <thread>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()),
      is_running_(false) {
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
 * This method controls the overall game flow, calling
 * necessary updates and rendering functions.
 */
void Game::run() {
    is_running_ = true;
    
    // Initialize game state
    food_->generate(5, 5);  // Place initial food
    
    while (is_running_) {
        // Process input (simplified for this example)
        // In a real implementation, this would handle user input
        
        // Update game state
        bool game_over = false;
        rules_->updateGameState(*snake_, *food_, *map_, game_over);
        
        if (game_over) {
            is_running_ = false;
            break;
        }
        
        // Render the game
        map_->draw();
        std::cout << "Snake position: (" << snake_->getX() << ", " << snake_->getY() << ")\n";
        std::cout << "Food position: (" << food_->getX() << ", " << food_->getY() << ")\n";
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Move snake (simplified - in real game, this would be based on input)
        snake_->move(1, 0);  // Move right for demo purposes
    }
    
    std::cout << "Game Over!\n";
}