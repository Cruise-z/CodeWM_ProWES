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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds({head.x, head.y})) {
    return true;
  }
  
  // Get all snake positions
  const auto& snake_positions = snake.GetPositions();
  
  // Check if head collides with any body segment
  // Skip the first position (head) when checking for collisions with body
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    const Position& segment = snake_positions[i];
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get food position
  auto food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.first && head.y == food_pos.second);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over, int& score) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Increment score
    score += 10;
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map_);
  }
}