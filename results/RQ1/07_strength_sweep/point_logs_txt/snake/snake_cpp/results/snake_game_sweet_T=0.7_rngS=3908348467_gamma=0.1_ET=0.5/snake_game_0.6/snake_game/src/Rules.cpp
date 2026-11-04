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
#include <algorithm>

Rules::Rules()
    : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& head = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head[0], head[1])) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& body = snake.GetBody();
  // Skip the first element (head) when checking for collisions
  auto body_segments = body.begin() + 1;
  
  // Iterate through body segments to check for collision
  for (auto it = body_segments; it != body.end(); ++it) {
    if (head[0] == (*it)[0] && head[1] == (*it)[1]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake head position
  const auto& head = snake.GetPosition();
  
  // Get food position
  const auto& food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (head[0] == food_pos[0] && head[1] == food_pos[1]);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int& score) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Increase score
    score++;
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map.GetWidth(), map.GetHeight());
  }
  
  return is_running_;
}