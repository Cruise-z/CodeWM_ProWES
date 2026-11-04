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
    : snake_(std::vector<int16_t>{5, 5}),
      food_(std::vector<int16_t>{7, 7}),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  int score = 0;
  bool game_running = true;
  
  while (game_running) {
    // Draw the game state
    map_.Draw();
    snake_.Grow(); // Grow the snake each turn
    food_.Generate(map_.GetWidth(), map_.GetHeight());
    
    // Update game state
    game_running = rules_.UpdateGameState(snake_, food_, map_, score);
    
    // Simple delay to control game speed (in a real implementation, this might be replaced with proper timing)
    // For now, we'll just simulate a small pause
    std::cout << "Score: " << score << std::endl;
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}