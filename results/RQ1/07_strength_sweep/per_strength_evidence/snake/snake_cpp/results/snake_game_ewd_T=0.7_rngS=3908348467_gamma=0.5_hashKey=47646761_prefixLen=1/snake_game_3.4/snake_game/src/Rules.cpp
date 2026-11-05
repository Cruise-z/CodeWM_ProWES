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

Rules::Rules() = default;

bool Rules::CheckCollision(const Position& head_position,
                           const std::vector<Position>& body_positions,
                           int map_width,
                           int map_height) const {
  // Check boundary collision
  if (head_position.first < 0 || head_position.first >= map_width ||
      head_position.second < 0 || head_position.second >= map_height) {
    return true;
  }

  // Check self collision (head collides with any body segment)
  for (const auto& segment : body_positions) {
    if (segment.first == head_position.first && 
        segment.second == head_position.second) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Position& snake_head,
                                 const Position& food_position) const {
  return (snake_head.first == food_position.first && 
          snake_head.second == food_position.second);
}

bool Rules::UpdateGameState(Snake& snake,
                            Food& food,
                            const Map& map) const {
  // This method could be expanded to handle more complex game state updates
  // For now, it primarily serves as a placeholder for future expansion
  
  // In a more complete implementation, this would:
  // 1. Check for collisions
  // 2. Check for food consumption
  // 3. Update snake position and growth
  // 4. Generate new food when needed
  // 5. Return whether the game should continue
  
  // For now, we'll just validate that we have a valid snake and map
  // In a real implementation, this would contain the logic to update the game state properly
  
  // Since the snake movement and food consumption happen outside this function,
  // we'll just validate that we have a reasonable game state here
  if (snake.GetPosition().empty()) {
    return false;  // Game over if snake has no body
  }
  
  // If we've made it this far, game continues
  return true;
}