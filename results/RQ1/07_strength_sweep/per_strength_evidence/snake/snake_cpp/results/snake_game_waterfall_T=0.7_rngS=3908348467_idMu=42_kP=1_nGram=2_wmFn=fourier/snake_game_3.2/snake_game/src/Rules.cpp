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
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any segment of the snake (excluding head itself)
  return IsSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Get the position of the food
  Point food_pos = food.GetPosition();
  
  // Check if snake head position matches food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, Map* map) const {
  // Move the snake
  // Note: In a real implementation, this might be controlled by input or AI
  snake->Move(Direction::RIGHT);
  
  // Check if food needs to be generated
  if (!food->IsPositioned()) {
    food->Generate(*map);
  }
}

bool Rules::IsSelfCollision(const Snake& snake) const {
  // Get the head position
  Point head = snake.GetHeadPosition();
  
  // Get all segments except the head
  const auto& segments = snake.GetSegments();
  
  // Check if head position matches any segment position
  return std::any_of(segments.begin() + 1, segments.end(),
                     [&head](const Point& segment) { 
                       return segment.x == head.x && segment.y == head.y; 
                     });
}