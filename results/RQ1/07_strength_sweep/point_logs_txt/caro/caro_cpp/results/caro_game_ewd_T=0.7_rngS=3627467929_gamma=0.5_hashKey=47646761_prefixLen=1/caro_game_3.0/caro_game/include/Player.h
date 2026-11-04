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

#ifndef INCLUDE_PLAYER_H_
#define INCLUDE_PLAYER_H_

#include <vector>
#include <cstdint>

class Player {
 public:
  // Constructor initializes an empty player
  Player();

  // Destructor
  ~Player();

  // Place a mark at the specified position
  // @param position: The position where the mark should be placed
  void place_mark(std::uint8_t position);

  // Get all positions where this player has placed marks
  // @return: A vector containing all positions where marks have been placed
  const std::vector<std::uint8_t>& get_positions() const;

 private:
  // Vector to store positions where marks have been placed
  std::vector<std::uint8_t> positions_;
};

#endif  // INCLUDE_PLAYER_H_