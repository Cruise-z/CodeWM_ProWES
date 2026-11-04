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
#include <stdexcept>

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head_position = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds({head_position.x, head_position.y})) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto snake_positions = snake.GetPositions();
  // Skip the first element (head) when checking for collisions with body
  auto body_segments = std::vector<Position>(snake_positions.begin() + 1, snake_positions.end());
  
  // Check if head position matches any body segment
  return std::find(body_segments.begin(), body_segments.end(), head_position) != body_segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position snake_head = snake.GetHeadPosition();
  
  // Get the food position
  auto food_position = food.GetPosition();
  
  // Check if the snake's head is at the same position as the food
  return (food_position.first == snake_head.x && food_position.second == snake_head.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(map_);
  }
}