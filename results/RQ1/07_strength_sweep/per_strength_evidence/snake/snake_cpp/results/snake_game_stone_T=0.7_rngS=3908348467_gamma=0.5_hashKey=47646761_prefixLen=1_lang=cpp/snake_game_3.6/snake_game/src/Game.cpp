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
  // In a real implementation, this would contain the main game loop
  // For now, we'll just demonstrate the basic orchestration
  std::cout << "Game started!" << std::endl;
  
  // Example of using the components
  food_.Generate();
  std::cout << "Food generated at: (" 
            << food_.GetPosition().first << ", " 
            << food_.GetPosition().second << ")" << std::endl;
            
  snake_.Move(Direction::UP);
  std::cout << "Snake moved up. New position: (" 
            << snake_.GetPosition()[0].first << ", " 
            << snake_.GetPosition()[0].second << ")" << std::endl;
            
  std::cout << "Game ended!" << std::endl;
}