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

Game::Game()
    : snake_(std::make_pair(5, 5)),
      food_(std::make_pair(8, 8)),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate(map_.GetWidth(), map_.GetHeight());
  
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, timing, and rendering
  std::cout << "Starting game...\n";
  
  // Check initial collision
  if (rules_.CheckCollision(snake_, map_)) {
    std::cout << "Game over: Snake collided with boundaries or itself\n";
    return;
  }
  
  // Check if food is consumed
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    food_.Consume();
    food_.Generate(map_.GetWidth(), map_.GetHeight());
  }
  
  // Update game state
  rules_.UpdateGameState(&snake_, &food_, map_);
  
  // Draw the game map
  map_.Draw();
  
  std::cout << "Game ended.\n";
}