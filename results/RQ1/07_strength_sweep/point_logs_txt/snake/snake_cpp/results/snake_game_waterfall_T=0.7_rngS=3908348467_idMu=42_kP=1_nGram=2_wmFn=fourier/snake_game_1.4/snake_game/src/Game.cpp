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
    : snake_(std::make_unique<Snake>(Position(5, 5))),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>(width, height)),
      rules_(std::make_unique<Rules>()) {
  // Generate initial food position
  food_->Generate(*map_);
}

void Game::Run() {
  const int delay_ms = 500;  // Game speed control
  
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the map
    map_->Draw();
    
    // Draw the snake
    std::cout << "Snake length: " << snake_->GetLength() << std::endl;
    
    // Draw the food
    std::cout << "Food position: (" << food_->GetPosition().x << ", " 
              << food_->GetPosition().y << ")" << std::endl;
    
    // Update game state
    rules_->UpdateGameState(*snake_, *food_, *map_);
    
    // Check for collisions
    if (rules_->CheckCollision(*snake_, *map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (rules_->CheckFoodConsumption(*snake_, *food_)) {
      snake_->Grow();
      food_->Consume();
      food_->Generate(*map_);
    }
    
    // Move the snake
    snake_->Move(Direction::kRight);  // Simple movement for demo
    
    // Wait before next frame
    std::this_thread::sleep_for(std::chrono::milliseconds(delay_ms));
  }
}