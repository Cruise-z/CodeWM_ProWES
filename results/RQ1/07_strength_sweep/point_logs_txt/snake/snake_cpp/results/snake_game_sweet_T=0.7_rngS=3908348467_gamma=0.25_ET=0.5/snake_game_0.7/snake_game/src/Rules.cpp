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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position (first element)
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;  // No head, no collision
  }
  
  auto head = snake_position.front();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;  // Collision with boundary
  }
  
  // Check if head collides with any body segment (excluding head itself)
  // We start from index 1 to skip the head
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;  // Collision with self
    }
  }
  
  return false;  // No collision
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;  // No snake, no consumption
  }
  
  auto head = snake_position.front();
  
  // Get food position
  auto food_pos = food.Consume();  // This will mark food as inactive
  
  // Check if head position matches food position
  if (food_pos.first != -1 && food_pos.second != -1) {  // Food was active
    return (head.first == food_pos.first && head.second == food_pos.second);
  }
  
  return false;  // No food to consume
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check if snake has reached maximum length (win condition)
  const auto& snake_position = snake->GetPosition();
  if (snake_position.size() >= kMaxSnakeLength) {
    return false;  // Game won
  }
  
  // Check if snake has collided
  if (CheckCollision(*snake, map)) {
    return false;  // Game over due to collision
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Generate();  // Generate new food after consumption
  }
  
  return true;  // Game continues
}