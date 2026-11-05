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

bool Rules::CheckCollision(const Snake& snake) const {
  // Get snake's head position
  auto head_position = snake.GetPosition();
  
  // Check if head position is outside map boundaries
  if (!map_.IsValidPosition(head_position[0], head_position[1])) {
    return true;
  }
  
  // In a more complex implementation, we would also check for self-collision
  // For now, we assume self-collision is handled elsewhere or not implemented
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake's head position and food position
  auto snake_position = snake.GetPosition();
  auto food_position = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (snake_position[0] == food_position[0] && 
          snake_position[1] == food_position[1]);
}

void Rules::UpdateGameState(Snake* snake, Food* food) const {
  // Check for collisions
  if (CheckCollision(*snake)) {
    // Handle collision - for now, we'll just return
    // In a real implementation, this might end the game
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food at a different location
    // Note: We don't want to generate food at the same position as the snake
    // This is a simplified version - a more robust implementation would avoid
    // placing new food on top of the snake
    food->Generate(map_.GetWidth(), map_.GetHeight());
  }
}