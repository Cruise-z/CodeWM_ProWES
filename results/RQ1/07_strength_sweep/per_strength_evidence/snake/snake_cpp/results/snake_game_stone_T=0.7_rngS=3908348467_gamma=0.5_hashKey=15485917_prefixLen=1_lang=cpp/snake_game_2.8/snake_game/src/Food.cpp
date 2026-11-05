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

#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * @param position The initial position of the food item.
 */
Food::Food(std::pair<int, int> position)
    : position_(position),
      is_active_(true) {
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * This method places food at a location that doesn't collide with
 * the snake's current body positions.
 * 
 * @param map The game map to generate food on.
 * @param snake The snake to avoid when generating food.
 */
void Food::Generate(const Map& map, const Snake& snake) {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Create distribution for random positions
  std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
  
  // Keep generating new positions until we find one that's not occupied
  std::pair<int, int> new_position;
  bool position_is_valid = false;
  
  while (!position_is_valid) {
    // Generate a random position
    new_position = {width_dist(gen), height_dist(gen)};
    
    // Check if this position is within map boundaries
    if (!map.IsValidPosition(new_position)) {
      continue;
    }
    
    // Check if this position collides with any snake segment
    bool collision_with_snake = false;
    for (const auto& segment : snake.GetSegments()) {
      if (segment == new_position) {
        collision_with_snake = true;
        break;
      }
    }
    
    // If no collision with snake, this is a valid position
    if (!collision_with_snake) {
      position_is_valid = true;
    }
  }
  
  // Set the new position and activate the food
  position_ = new_position;
  is_active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * This method is called when the snake moves onto the food's position.
 */
void Food::Consume() {
  is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The coordinates of the food item.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if food is currently active (exists in the game).
 * 
 * @return True if food exists, false otherwise.
 */
bool Food::IsActive() const {
  return is_active_;
}