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

Rules::Rules() {
}

bool Rules::CheckCollision(const Position& position, const Map& map, const Snake& snake) const {
  // Check boundary collision
  if (!map.IsValidPosition(position)) {
    return true;
  }
  
  // Check self-collision (snake body)
  auto body_positions = snake.GetBodyPositions();
  // Skip the head position as it's the one we're checking
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (position.x == body_positions[i].x && position.y == body_positions[i].y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Position& snake_head_position, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Position food_position = food.GetPosition();
  return (snake_head_position.x == food_position.x && 
          snake_head_position.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // This method is intentionally left blank in the current implementation
  // as the game loop in Game.cpp handles state updates directly
  // This could be expanded to handle more complex game state transitions
}