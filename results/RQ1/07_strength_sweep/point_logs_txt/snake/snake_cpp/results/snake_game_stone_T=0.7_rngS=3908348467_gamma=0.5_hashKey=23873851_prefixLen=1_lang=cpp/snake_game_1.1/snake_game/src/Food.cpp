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
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random position on the game map.
 */
Food::Food() : position_(0, 0) {
  // Seed the random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19); // Assuming 20x20 map
  
  // Generate a random position
  position_.first = dis(gen);
  position_.second = dis(gen);
}

/**
 * @brief Generates a new position for the food.
 * 
 * This method places the food at a new random location on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param snake_position The current position of the snake's head.
 * @param snake_body The current body segments of the snake.
 */
void Food::Generate(std::pair<int, int> snake_position,
                    const std::vector<std::pair<int, int>>& snake_body) {
  // Seed the random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19); // Assuming 20x20 map
  
  bool valid_position = false;
  while (!valid_position) {
    // Generate a new random position
    position_.first = dis(gen);
    position_.second = dis(gen);
    
    // Check if the new position overlaps with snake head
    if (position_ == snake_position) {
      continue;
    }
    
    // Check if the new position overlaps with any snake body segment
    valid_position = true;
    for (const auto& segment : snake_body) {
      if (position_ == segment) {
        valid_position = false;
        break;
      }
    }
  }
}

/**
 * @brief Consumes the food and returns its position.
 * 
 * This method marks the food as consumed and returns its position.
 * After consumption, the food should be regenerated.
 * 
 * @return std::pair<int, int> The position where the food was consumed.
 */
std::pair<int, int> Food::Consume() {
  return position_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
  return position_;
}