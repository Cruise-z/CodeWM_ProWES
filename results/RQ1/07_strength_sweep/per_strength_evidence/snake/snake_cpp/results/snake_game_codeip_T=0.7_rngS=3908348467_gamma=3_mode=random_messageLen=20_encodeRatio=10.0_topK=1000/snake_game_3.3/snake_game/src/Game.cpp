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
      map_(new Map(20, 20)),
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
 * This method executes the game lifecycle including initialization,
 * game updates, and rendering until the game ends.
 */
void Game::run() {
    is_running_ = true;
    
    // Initialize game state
    food_->generate();
    
    while (is_running_) {
        // Process game logic
        bool game_continue = rules_->update_game_state(*snake_, *food_, *map_);
        
        if (!game_continue) {
            is_running_ = false;
            break;
        }
        
        // In a real implementation, this would handle rendering
        // For now, we'll just simulate a simple game loop
        std::cout << "Snake length: " << snake_->get_length() << std::endl;
        std::cout << "Food position: (" << food_->get_position().x << ", " << food_->get_position().y << ")" << std::endl;
        
        // Simple delay to make the game observable
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game Over! Final snake length: " << snake_->get_length() << std::endl;
}