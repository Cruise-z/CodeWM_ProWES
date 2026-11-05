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

#ifndef INCLUDE_BIRD_H_
#define INCLUDE_BIRD_H_

/**
 * @brief Represents the bird in the Flappy Bird game.
 */
class Bird {
 public:
  /**
   * @brief Constructs a new Bird object.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings.
   */
  void flap();

  /**
   * @brief Lets the bird fall due to gravity.
   */
  void fall();

  /**
   * @brief Gets the current vertical position of the bird.
   * 
   * @return float The y-coordinate of the bird's position.
   */
  float getPosition() const;

 private:
  float position_y_;
  float velocity_y_;
  static constexpr float kGravity_ = 0.5f;
  static constexpr float kFlapStrength_ = -8.0f;
};

#endif  // INCLUDE_BIRD_H_