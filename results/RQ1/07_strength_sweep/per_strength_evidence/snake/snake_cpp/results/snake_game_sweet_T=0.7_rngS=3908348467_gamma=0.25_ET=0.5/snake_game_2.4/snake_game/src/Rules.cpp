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

#include "Rules.h"

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check for self collision first
  if (CheckSelfCollision(snake)) {
    return true;
  }
  
  // Check for boundary collision
  if (CheckBoundaryCollision(snake, map)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head_position = snake_position.front();
  
  // Get the food position
  auto food_position = food.GetPosition();
  
  // Check if head position matches food position
  return (head_position.first == food_position.first && 
          head_position.second == food_position.second);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate();
  }
  
  return true; // Continue game
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  const auto& snake_positions = snake.GetPosition();
  
  // If snake has less than 2 segments, no self collision possible
  if (snake_positions.size() < 2) {
    return false;
  }
  
  // Get the head position
  auto head_position = snake_positions.front();
  
  // Check if head position matches any other segment (excluding the head itself)
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i].first == head_position.first && 
        snake_positions[i].second == head_position.second) {
      return true; // Self collision detected
    }
  }
  
  return false; // No self collision
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  const auto& snake_positions = snake.GetPosition();
  
  // If snake has no segments, no collision
  if (snake_positions.empty()) {
    return false;
  }
  
  // Get the head position
  auto head_position = snake_positions.front();
  
  // Check if head position is within map boundaries
  return !map.IsWithinBounds(head_position);
}