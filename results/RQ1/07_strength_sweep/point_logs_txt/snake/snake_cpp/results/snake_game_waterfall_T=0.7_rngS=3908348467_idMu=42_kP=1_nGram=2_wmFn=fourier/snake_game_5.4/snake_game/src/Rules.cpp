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
  if (HasSelfCollision(snake)) {
    return true;
  }
  
  // Check if snake head is out of map bounds
  if (IsOutOfBounds(snake, map)) {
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

void Rules::UpdateGameState(Snake* snake, Food* food, Map* map) const {
  // This method is meant to be called after each game tick to update the state
  // In a more complex implementation, this might handle scoring, level progression, etc.
  
  // For now, we simply check if the snake ate food
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate(*map);
  }
  
  // Check for collisions
  if (CheckCollision(*snake, *map)) {
    // Game over logic would go here in a more complete implementation
  }
}

bool Rules::HasSelfCollision(const Snake& snake) const {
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

bool Rules::IsOutOfBounds(const Snake& snake, const Map& map) const {
  Position head = snake.GetHeadPosition();
  return !map.IsWithinBounds(head);
}