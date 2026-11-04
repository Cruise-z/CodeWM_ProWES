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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;  // Empty snake can't collide
  }
  
  auto head = snake_position.front();
  
  // Check boundary collision
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check self collision (skip the head)
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;  // Self collision
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;  // Empty snake can't consume food
  }
  
  auto head = snake_position.front();
  
  // Get food position
  auto food_pos = food.Consume();  // This will mark food as inactive and return its position
  
  // Check if snake head is at food position
  if (food_pos.first != -1 && food_pos.second != -1) {
    return (head == food_pos);
  }
  
  return false;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check if game should continue
  if (!is_running_) {
    return false;
  }
  
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();  // Grow the snake
    food->Generate();  // Generate new food
  }
  
  return is_running_;  // Continue if game is still running
}