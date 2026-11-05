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

Game::Game() : snake_(Position{5, 5}), 
               food_(Position{8, 8}), 
               map_(10, 10), 
               rules_(),
               is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // In a real implementation, this would contain the main game loop
  // For now, we'll just demonstrate the basic workflow
  std::cout << "Game started\n";
  
  // Demonstrate basic interaction between components
  snake_.Move(Direction::kUp);
  std::cout << "Snake moved\n";
  
  food_.Generate(map_);
  std::cout << "Food generated\n";
  
  map_.Draw();
  std::cout << "Map drawn\n";
  
  // Check collision (should not collide in this simple case)
  if (rules_.CheckCollision(snake_, map_)) {
    std::cout << "Collision detected!\n";
    is_running_ = false;
  } else {
    std::cout << "No collision\n";
  }
  
  // Check food consumption
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    std::cout << "Food consumed!\n";
    snake_.Grow();
    std::cout << "Snake grew\n";
  } else {
    std::cout << "No food consumed\n";
  }
  
  std::cout << "Game ended\n";
}