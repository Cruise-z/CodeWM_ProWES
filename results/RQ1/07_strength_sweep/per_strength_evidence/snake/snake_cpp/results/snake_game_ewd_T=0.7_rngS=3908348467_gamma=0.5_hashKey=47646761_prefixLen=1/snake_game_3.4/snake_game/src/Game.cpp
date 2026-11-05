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

Game::Game() : Game(10, 10) {}

Game::Game(int width, int height)
    : snake_(Snake({width / 2, height / 2})),
      food_(Food()),
      map_(Map(width, height)),
      rules_(Rules()) {}

void Game::Run() {
  // Simple game loop for demonstration
  // In a real implementation, this would likely be more complex
  // and might involve input handling, timing, etc.
  
  std::cout << "Starting game loop..." << std::endl;
  
  // Generate initial food
  food_.Generate();
  
  // Basic game loop - in a real implementation this would be more robust
  // and handle input, timing, rendering, etc.
  for (int i = 0; i < 5; ++i) {
    // Move snake
    snake_.Move(Direction::UP);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_.GetPosition()[0], 
                              std::vector<Position>(snake_.GetPosition().begin() + 1, 
                                                   snake_.GetPosition().end()),
                              map_.GetWidth(),
                              map_.GetHeight())) {
      std::cout << "Collision detected! Game over." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_.GetPosition()[0], 
                                    food_.GetPosition())) {
      // Grow snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game over!" << std::endl;
      break;
    }
    
    std::cout << "Round " << (i+1) << " completed." << std::endl;
  }
  
  std::cout << "Game finished." << std::endl;
}