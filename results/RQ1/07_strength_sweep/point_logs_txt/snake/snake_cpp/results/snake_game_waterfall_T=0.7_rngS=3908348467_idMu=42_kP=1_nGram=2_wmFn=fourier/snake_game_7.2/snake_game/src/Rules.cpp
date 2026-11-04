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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head collides with itself
  if (IsSelfCollision(snake)) {
    return true;
  }
  
  // Check if snake head is out of map bounds
  if (IsBoundaryCollision(snake, map)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the position of the snake's head
  Position head_position = snake.GetHeadPosition();
  
  // Get the position of the food
  Position food_position = food.GetPosition();
  
  // Check if the head position matches the food position
  return (head_position.x == food_position.x && 
          head_position.y == food_position.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is responsible for updating the game state based on the current conditions.
  // In this simple implementation, it does nothing beyond collision and food checks,
  // which are handled elsewhere in the game loop.
  
  // In a more complex game, this might handle scoring, level progression, etc.
}

bool Rules::IsSelfCollision(const Snake& snake) const {
  Position head = snake.GetHeadPosition();
  
  // Iterate through all segments except the head
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Position segment = snake.GetSegment(i);  // This method needs to be added to Snake class
    
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::IsBoundaryCollision(const Snake& snake, const Map& map) const {
  Position head = snake.GetHeadPosition();
  return !map.IsInBounds(head);
}