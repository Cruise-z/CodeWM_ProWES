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

Rules::Rules() : game_over_(false) {}

bool Rules::CheckCollision(const Position& head_position,
                           const std::vector<Position>& body_positions,
                           int map_width,
                           int map_height) const {
  // Check boundary collision
  if (head_position.first < 0 || head_position.first >= map_width ||
      head_position.second < 0 || head_position.second >= map_height) {
    return true;
  }

  // Check self collision (excluding head)
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (head_position == body_positions[i]) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Position& snake_head,
                                 const Position& food_position) const {
  return snake_head == food_position;
}

bool Rules::UpdateGameState(Snake& snake,
                            Food& food,
                            const Map& map) const {
  // Check for collisions
  if (CheckCollision(snake.GetHeadPosition(), 
                     snake.GetPosition(), 
                     map.GetWidth(), 
                     map.GetHeight())) {
    game_over_ = true;
    return false;
  }

  // Check for food consumption
  if (CheckFoodConsumption(snake.GetHeadPosition(), 
                          food.Generate())) {
    snake.Grow();
    food.Consume();
    // Generate new food after consumption
    food.Generate();
  }

  return !game_over_;
}