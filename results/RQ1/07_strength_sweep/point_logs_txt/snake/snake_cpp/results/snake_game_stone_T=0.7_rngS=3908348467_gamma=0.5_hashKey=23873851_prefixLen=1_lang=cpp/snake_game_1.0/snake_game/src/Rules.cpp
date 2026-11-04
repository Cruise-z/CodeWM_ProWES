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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with references to game components.
 * 
 * @param snake Reference to the game's snake instance
 * @param food Reference to the game's food instance
 * @param map Reference to the game's map instance
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake),
      food_(food),
      map_(map) {
}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with its own body.
 * 
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision() const {
  // Check boundary collision
  const auto head_position = snake_.GetHeadPosition();
  if (!map_.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check self collision
  const auto segments = snake_.GetSegments();
  // Skip the head segment as it's always at the front
  const auto body_segments = std::vector<std::pair<int, int>>(segments.begin() + 1, segments.end());
  
  return std::find(body_segments.begin(), body_segments.end(), head_position) != body_segments.end();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head is currently at the same position as the food.
 * 
 * @return bool True if food has been consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption() const {
  if (!food_.IsAvailable()) {
    return false;
  }
  
  const auto head_position = snake_.GetHeadPosition();
  const auto food_position = food_.GetPosition();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method should be called after each game tick to update the game state,
 * including handling food consumption, snake growth, and game over conditions.
 * 
 * @param is_game_over Reference to a boolean flag indicating if the game is over
 * @param is_paused Reference to a boolean flag indicating if the game is paused
 */
void Rules::UpdateGameState(bool* is_game_over, bool* is_paused) const {
  // In a more complex implementation, this could handle:
  // - Score updates
  // - Level progression
  // - Pause/resume logic
  // - Power-up activation
  
  // For now, we just ensure the pointers are valid
  if (is_game_over == nullptr || is_paused == nullptr) {
    return;
  }
  
  // Example of potential future expansion:
  // if (score >= next_level_threshold) {
  //   level_++;
  //   // Adjust game speed, difficulty, etc.
  // }
}