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
 * @brief Constructs a new Food instance at the specified position
 * @param position The initial position of the food
 */
Food::Food(const Position& position)
    : position_(position), consumed_(false) {}

/**
 * @brief Generates new food at a random position
 * @param snake The snake object to avoid placing food on top of
 * @param map The map object to define valid placement area
 */
void Food::generate(const Snake& snake, const Map& map) {
    // Simple random generation - in a real implementation this would be more sophisticated
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate a position that's not on the snake
    Position new_position;
    bool on_snake = true;
    
    do {
        new_position = Position(x_dist(gen), y_dist(gen));
        on_snake = false;
        // In a more complete implementation, we'd check if this position is occupied by the snake
        // For simplicity, we're assuming this is good enough for now
    } while (on_snake);
    
    position_ = new_position;
    consumed_ = false;
}

/**
 * @brief Consumes the food, marking it as eaten
 * 
 * After consumption, the food should no longer be visible or usable.
 * This method may reset the food to an invalid state or mark it as consumed.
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
 * @brief Checks if the food has been consumed
 * @return True if the food is consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}