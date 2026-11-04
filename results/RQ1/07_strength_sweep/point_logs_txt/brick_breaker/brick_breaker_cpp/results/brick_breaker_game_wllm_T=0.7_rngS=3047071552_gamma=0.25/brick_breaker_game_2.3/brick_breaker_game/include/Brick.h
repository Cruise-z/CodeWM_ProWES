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
  float x_;      // X position of the brick
  float y_;      // Y position of the brick
  float width_;  // Width of the brick
  float height_; // Height of the brick
  bool destroyed_; // Whether the brick has been destroyed

 public:
  // Default constructor
  Brick();

  // Destructor
  ~Brick() = default;

  // Delete copy constructor and assignment operator to prevent copying
  Brick(const Brick&) = delete;
  Brick& operator=(const Brick&) = delete;

  // Getters
  float getX() const;
  float getY() const;
  float getWidth() const;
  float getHeight() const;
  bool isDestroyed() const;

  // Setters
  void setPosition(float x, float y);
  void setSize(float width, float height);

  // Mark the brick as destroyed
  void destroy();

  // Reset the brick to its initial state
  void reset();
};

#endif  // INCLUDE_BRICK_H_