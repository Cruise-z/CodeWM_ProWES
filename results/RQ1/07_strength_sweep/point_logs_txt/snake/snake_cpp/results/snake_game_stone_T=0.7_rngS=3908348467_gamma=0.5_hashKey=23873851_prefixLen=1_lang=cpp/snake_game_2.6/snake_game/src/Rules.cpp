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
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds({head.x, head.y})) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& segments = snake.GetSegments();
  for (size_t i = 1; i < segments.size(); ++i) {
    if (PositionsEqual(head, segments[i])) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get the food's position
  Position food_pos = food.GetPosition();
  
  // Check if head position equals food position
  return PositionsEqual(head, food_pos);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collision
  if (CheckCollision(snake, map)) {
    // Collision logic would typically end the game
    // For now, we'll just return as collision handling is done elsewhere
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
  }
}

bool Rules::PositionsEqual(const Position& pos1, const Position& pos2) const {
  return (pos1.x == pos2.x && pos1.y == pos2.y);
}