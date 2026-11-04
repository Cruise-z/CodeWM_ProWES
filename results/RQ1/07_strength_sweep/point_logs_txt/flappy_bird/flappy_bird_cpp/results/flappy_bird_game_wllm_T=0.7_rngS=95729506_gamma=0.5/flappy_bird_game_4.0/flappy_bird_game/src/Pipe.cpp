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

#include "Pipe.h"

/**
 * @brief Constructor for Pipe
 * 
 * Initializes the pipe with default properties.
 */
Pipe::Pipe() : x_(800.0f), gap_position_(300.0f), passed_(false) {}

/**
 * @brief Move the pipe horizontally
 * 
 * This method updates the pipe's position to create the illusion
 * of the bird moving through the level.
 */
void Pipe::move() {
    x_ -= kSpeed_;
}

/**
 * @brief Generate a new pipe pair
 * 
 * Creates a new set of top and bottom pipes at the specified position.
 * 
 * @param x The X position where the pipe pair should be generated
 */
void Pipe::generate(float x) {
    x_ = x;
    // Randomly generate gap position between reasonable bounds
    gap_position_ = 150.0f + static_cast<float>(rand() % 200);
    passed_ = false;
}

/**
 * @brief Get the pipe's current X position
 * 
 * @return float The current X coordinate of the pipe
 */
float Pipe::getX() const {
    return x_;
}

/**
 * @brief Get the pipe's gap position
 * 
 * @return float The Y coordinate of the gap between pipes
 */
float Pipe::getGapPosition() const {
    return gap_position_;
}

/**
 * @brief Check if the pipe has moved off-screen
 * 
 * @return bool True if the pipe is no longer visible on screen
 */
bool Pipe::isOffScreen() const {
    return x_ < -kWidth_;
}

/**
 * @brief Check if the bird has passed the pipe
 * 
 * @return bool True if the bird has passed this pipe
 */
bool Pipe::hasPassed() const {
    return passed_;
}

/**
 * @brief Mark the pipe as passed
 * 
 * Sets the flag indicating that the bird has successfully passed this pipe.
 */
void Pipe::markAsPassed() {
    passed_ = true;
}