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
    : is_game_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  if (!map.IsWithinBounds(snake.GetHeadPosition())) {
    return true;
  }
  
  // Check if snake collides with itself
  auto snake_positions = snake.GetPositions();
  auto head_position = snake.GetHeadPosition();
  
  // Remove head position from the list since we're checking if head collides with body
  snake_positions.erase(snake_positions.begin());
  
  // Check if head position matches any body segment
  return std::find(snake_positions.begin(), snake_positions.end(), head_position) != snake_positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.GetHeadPosition() == food.GetPosition() && food.IsActive();
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(snake, map)) {
    is_game_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    food.Generate(map.GetWidth(), map.GetHeight());
  }
  
  return is_game_running_;
}