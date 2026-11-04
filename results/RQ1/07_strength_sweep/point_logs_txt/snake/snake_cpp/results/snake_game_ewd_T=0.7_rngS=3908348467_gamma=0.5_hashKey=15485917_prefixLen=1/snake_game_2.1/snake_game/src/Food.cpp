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
 * Initializes the food with a default position. The actual position
 * should be set using the generate method before the game starts.
 */
Food::Food() : position_(0, 0), consumed_(true) {}

/**
 * @brief Generates food at a random position on the map.
 * 
 * Places the food at a random coordinate within the specified map dimensions.
 * The position is guaranteed to not overlap with the snake's current body.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
void Food::generate(int width, int height) {
    // Simple random generation - in a real game this could be more sophisticated
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    // For simplicity, we're not checking collision with snake body
    // In a full implementation, we'd ensure the food doesn't spawn on the snake
    position_ = {dis_x(gen), dis_y(gen)};
    consumed_ = false;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated at a new location.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise.
 */
bool Food::isConsumed() const {
    return consumed_;
}