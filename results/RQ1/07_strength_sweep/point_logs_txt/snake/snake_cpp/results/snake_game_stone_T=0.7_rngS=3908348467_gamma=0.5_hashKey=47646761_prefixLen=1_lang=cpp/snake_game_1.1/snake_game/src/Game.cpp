/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Game.h"
#include <iostream>
#include <chrono>
#include <thread>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(Point{10, 10}),  // Start snake in the middle of the default map
      food_(map_),             // Initialize food on the map
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by calling the appropriate
 * methods on game components in the correct sequence.
 */
void Game::Run() {
  // Initial draw
  map_.Draw();
  
  // Simple game loop with fixed delay for demonstration
  while (!game_over_) {
    // Move the snake (in a real implementation, this would be based on input)
    snake_.Move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over_ = true;
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Consume the food
      food_.Consume();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    game_over_ = !rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the updated state
    map_.Draw();
    
    // Small delay to make the game visible
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}