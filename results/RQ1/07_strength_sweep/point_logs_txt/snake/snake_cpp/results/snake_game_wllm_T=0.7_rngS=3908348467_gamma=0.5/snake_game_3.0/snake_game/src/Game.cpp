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

Game::Game() : Game(20, 20) {}

Game::Game(int width, int height)
    : snake_(), food_(), map_(width, height), rules_() {}

void Game::Run() {
  while (true) {
    UpdateGameState();
    Draw();
    HandleCollisions();
    HandleFoodConsumption();
    
    // Simple delay to control game speed (could be replaced with actual timing)
    // For now, we just continue the loop
  }
}

void Game::UpdateGameState() {
  snake_.Move(Direction::kRight);  // Example movement, could be input-driven
  rules_.UpdateGameState(snake_, food_, map_);
}

void Game::Draw() {
  map_.Draw();
}

void Game::HandleCollisions() {
  if (rules_.CheckBoundaryCollision(snake_, map_) || 
      rules_.CheckSelfCollision(snake_)) {
    std::cout << "Game Over!" << std::endl;
    exit(0);
  }
}

void Game::HandleFoodConsumption() {
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    food_.Generate(map_);
  }
}