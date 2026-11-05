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

// Forward declaration to avoid circular dependency
class Player {
 public:
  // Default constructor
  Player();

  // Default destructor
  ~Player();

  // Place a mark at the specified position
  // @param position: The position where the mark should be placed (0-8)
  void place_mark(int position);
  
  // Check if a mark exists at the specified position
  // @param position: The position to check (0-8)
  // @return: true if mark exists at position, false otherwise
  bool has_mark_at(int position) const;

 private:
  // Internal representation of the player's marks
  // Using a boolean array to track which positions have marks
  bool marks_[9];
};

#endif  // INCLUDE_PLAYER_H_