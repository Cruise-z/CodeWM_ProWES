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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

class Brick {
 private:
  float x_;           // X coordinate of the brick's position
  float y_;           // Y coordinate of the brick's position
  float width_;       // Width of the brick
  float height_;      // Height of the brick
  bool alive_;        // Whether the brick is still alive (not destroyed)

 public:
  // Constructor with default values
  explicit Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f, bool alive = true);

  // Getters for position
  float getPositionX() const;
  float getPositionY() const;

  // Setters for position
  void setPosition(float x, float y);

  // Getters for dimensions
  float getWidth() const;
  float getHeight() const;

  // Check if the brick is alive
  bool isAlive() const;

  // Destroy the brick
  void destroy();
};

#endif  // INCLUDE_BRICK_H_