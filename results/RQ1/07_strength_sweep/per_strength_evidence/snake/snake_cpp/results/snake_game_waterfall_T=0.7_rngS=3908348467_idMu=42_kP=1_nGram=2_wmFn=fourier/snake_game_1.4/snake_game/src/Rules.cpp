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
  // Check if snake has collided with itself or the map boundaries
  return HasSelfCollision(snake) || IsOutOfBounds(snake, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if the snake head position matches the food position
  return snake.GetHeadPosition() == food.GetPosition();
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // Game over logic would go here if implemented
    return;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    // Consume the food
    food.Consume();
    // Generate new food
    food.Generate(map);
  }
}

bool Rules::HasSelfCollision(const Snake& snake) const {
  // Get the snake head position
  Position head = snake.GetHeadPosition();
  
  // Iterate through all segments except the head
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (head == snake.GetHeadPosition()) {
      return true;
    }
  }
  
  return false;
}

bool Rules::IsOutOfBounds(const Snake& snake, const Map& map) const {
  // Get the snake head position
  Position head = snake.GetHeadPosition();
  
  // Check if the head position is within map bounds
  return !map.IsWithinBounds(head);
}