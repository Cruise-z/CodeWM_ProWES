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
 * @brief Constructs a new Food instance at the given position
 * @param position The initial position of the food
 */
Food::Food(const Position& position)
    : position_(position),
      consumed_(false) {
}

/**
 * @brief Generates new food at a random position on the map
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 */
void Food::generate(int map_width, int map_height) {
    // Ensure valid map dimensions
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Generate random position within map boundaries
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    position_ = Position(x_dist(gen), y_dist(gen));
    consumed_ = false;
}

/**
 * @brief Consumes the current food item
 * 
 * This method marks the food as consumed and prepares it for
 * regeneration at a new location.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food
 * @return The position of the food
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently consumed
 * @return True if the food is consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}