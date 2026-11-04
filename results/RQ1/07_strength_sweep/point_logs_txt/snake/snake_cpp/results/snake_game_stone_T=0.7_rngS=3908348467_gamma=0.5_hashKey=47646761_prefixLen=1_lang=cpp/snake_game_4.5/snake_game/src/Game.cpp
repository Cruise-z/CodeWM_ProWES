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

Game::Game() : Game(10, 10) {}

Game::Game(int width, int height)
    : snake_(Snake({width / 2, height / 2})),
      food_(Food()),
      map_(Map(width, height)),
      rules_(Rules()) {
}

void Game::Run() {
  // Generate initial food
  food_.Generate(map_);
  
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.GetPosition();  // This would normally trigger drawing in a real implementation
    
    // Simple input handling (in a real implementation, this would be more robust)
    std::cout << "Use WASD to control the snake. Press Q to quit.\n";
    
    // Move snake (for now, hardcoded to UP)
    snake_.Move(Direction::UP);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_.GetHeadPosition(), 
                              snake_.GetPosition(), 
                              map_)) {
      std::cout << "Game Over! Snake hit the wall or itself.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_.GetHeadPosition(), 
                                    food_.GetPosition())) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    // Update game state
    GameState state = rules_.UpdateGameState(
        snake_.GetHeadPosition(),
        snake_.GetPosition(),
        food_.GetPosition(),
        map_);
    
    if (state == GameState::GAME_OVER) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}