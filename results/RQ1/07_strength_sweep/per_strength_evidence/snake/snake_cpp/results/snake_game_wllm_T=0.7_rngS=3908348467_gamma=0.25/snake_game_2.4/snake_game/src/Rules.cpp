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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  // We skip the first segment (head) since it's the one we're checking
  std::vector<Point> segments = snake.GetSegments();
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i].x == head.x && segments[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Get the food's position
  Point food_pos = food.GetPosition();
  
  // Check if the head position matches the food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if snake has reached maximum length (win condition)
  if (snake.GetLength() >= kMaxSnakeLength) {
    return false; // Game ends when snake reaches max length
  }
  
  // Check if food was consumed
  if (food.IsConsumed()) {
    // Food was consumed, so we need to generate new food
    food.Generate(snake);
  }
  
  // If food wasn't consumed, we don't need to do anything special
  // The game continues normally
  
  return true; // Game continues
}