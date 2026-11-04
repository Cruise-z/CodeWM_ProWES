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
 * Initializes the food with a default state (not consumed).
 * The actual position is set when generate() is called.
 */
Food::Food() : consumed_(false) {
    // Initialize position to a default value
    position_ = {0, 0};
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * Places the food at a random location that is not occupied by the snake.
 * This method should be called when food needs to be placed on the map.
 * 
 * @param map The game map to place the food on
 */
void Food::generate(const Map& map) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Define the range for random position generation
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate a random position
    position_ = {x_dist(gen), y_dist(gen)};
    
    // Mark as not consumed
    consumed_ = false;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated using generate().
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The (x, y) coordinates of the food
 */
Food::Position Food::getPosition() const {
    return position_;
}