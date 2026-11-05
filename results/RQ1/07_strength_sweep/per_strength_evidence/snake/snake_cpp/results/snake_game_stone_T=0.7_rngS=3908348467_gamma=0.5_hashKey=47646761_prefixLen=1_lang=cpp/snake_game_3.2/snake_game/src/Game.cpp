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
    : snake_(), food_(), map_(), rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
  
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    map_.Draw();
    
    // In a real implementation, this would handle input
    // For now, we'll just simulate movement
    snake_.Move(Direction::RIGHT);
    
    // Small delay to make the game visible
    // In a real implementation, this would be replaced with proper timing
    std::cout << "Snake moved, checking state...\n";
  }
  
  std::cout << "Game Over!\n";
}