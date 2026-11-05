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
#include <random>

/**
 * @brief Construct a new Pipe object
 */
Pipe::Pipe() 
    : x_position_(800.0f),
      top_height_(0.0f),
      bottom_y_(0.0f),
      bottom_height_(0.0f) {
    generate();
}

/**
 * @brief Destroy the Pipe object
 */
Pipe::~Pipe() = default;

/**
 * @brief Move the pipe horizontally
 * 
 * This method updates the pipe's position to simulate movement
 * from right to left across the screen.
 */
void Pipe::move() {
    x_position_ -= kSpeed_;
}

/**
 * @brief Generate a new pipe at a random height
 * 
 * This method creates a new pipe with a random vertical position
 * to create varying obstacles for the player.
 */
void Pipe::generate() {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<float> dis(100.0f, 500.0f);
    
    top_height_ = dis(gen);
    bottom_y_ = top_height_ + kGap_;
    bottom_height_ = 600.0f - bottom_y_;
    x_position_ = 800.0f;
}