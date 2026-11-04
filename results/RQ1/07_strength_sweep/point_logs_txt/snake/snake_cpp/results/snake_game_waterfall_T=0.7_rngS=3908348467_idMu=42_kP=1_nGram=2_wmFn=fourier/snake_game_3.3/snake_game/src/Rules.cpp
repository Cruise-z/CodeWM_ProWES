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
  Point head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with snake's body
  return map.IsCollisionWithSnake(head, snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is available, no consumption occurs
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get positions of snake head and food
  Point snake_head = snake.GetHeadPosition();
  Point food_pos = food.GetPosition();
  
  // Check if they occupy the same position
  return IsPointEqual(snake_head, food_pos);
}

void Rules::UpdateGameState(Snake* snake, Food* food, Map* map) const {
  // This method currently does nothing as the game loop handles the state updates
  // In a more complex implementation, this could handle scoring, level progression, etc.
}

bool Rules::IsPointEqual(const Point& p1, const Point& p2) const {
  return (p1.x == p2.x) && (p1.y == p2.y);
}