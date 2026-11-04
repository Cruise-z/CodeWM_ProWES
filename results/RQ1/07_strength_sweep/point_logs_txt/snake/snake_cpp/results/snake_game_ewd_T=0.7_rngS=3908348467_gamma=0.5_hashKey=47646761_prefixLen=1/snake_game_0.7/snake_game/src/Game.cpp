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
    : snake_(Point(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_() {
}

void Game::Run() {
  int32_t score = 0;
  bool game_over = false;
  
  // Initialize food position
  food_.Generate(snake_);
  
  while (!game_over) {
    // Clear screen (placeholder for actual drawing)
    system("clear");  // Note: This is platform-specific
    
    // Draw the game state
    map_.Draw();
    
    // Display score
    std::cout << "Score: " << score << std::endl;
    
    // Update game state
    game_over = !rules_.UpdateGameState(snake_, food_, map_, score);
    
    // Brief pause to control game speed
    usleep(500000);  // 0.5 seconds
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}