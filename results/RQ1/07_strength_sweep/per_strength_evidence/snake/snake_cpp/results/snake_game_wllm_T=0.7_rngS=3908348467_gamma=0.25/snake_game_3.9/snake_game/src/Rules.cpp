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

bool Rules::CheckCollision(const Position& position, const Map& map, const Snake& snake) const {
  // Check boundary collision first
  if (IsBoundaryCollision(position, map)) {
    return true;
  }
  
  // Check self collision (excluding the head which is at the given position)
  return IsSelfCollision(position, snake);
}

bool Rules::CheckFoodConsumption(const Position& snake_head, const Food& food) const {
  // Check if food is available and at the same position as snake head
  if (!food.IsAvailable()) {
    return false;
  }
  
  Position food_position = food.GetPosition();
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Get current head position
  Position head_pos = snake.GetHeadPosition();
  
  // Check for collisions
  bool collision = CheckCollision(head_pos, map, snake);
  if (collision) {
    // Game over logic would go here
    // For now, we just return as this is just a rule update
    return;
  }
  
  // Check for food consumption
  bool food_consumed = CheckFoodConsumption(head_pos, food);
  if (food_consumed) {
    snake.Grow();
    food.Consume();  // Remove consumed food
  }
}

bool Rules::IsBoundaryCollision(const Position& position, const Map& map) const {
  return !map.IsValidPosition(position);
}

bool Rules::IsSelfCollision(const Position& position, const Snake& snake) const {
  // Iterate through snake body segments (excluding head)
  std::vector<Position> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (position.x == body[i].x && position.y == body[i].y) {
      return true;
    }
  }
  return false;
}