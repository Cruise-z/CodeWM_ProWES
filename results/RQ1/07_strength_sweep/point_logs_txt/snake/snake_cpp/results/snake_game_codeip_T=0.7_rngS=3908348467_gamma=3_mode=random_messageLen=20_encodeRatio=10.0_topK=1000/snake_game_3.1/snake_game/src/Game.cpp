#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map(20, 20)),
      rules_(new Rules()),
      is_running_(true) {}

Game::~Game() {
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}

void Game::run() {
    // Initialize game state
    food_->generate();
    
    while (is_running_) {
        // Process game logic
        is_running_ = rules_->update_game_state(*snake_, *food_, *map_);
        
        // In a real implementation, this would handle input, rendering, etc.
        // For this simplified version, we'll just simulate a simple loop
        
        // Small delay to control game speed (in a real implementation)
        // std::this_thread::sleep_for(std::chrono::milliseconds(100));
    }
}