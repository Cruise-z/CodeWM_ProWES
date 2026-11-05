"""
Game state management module for the tank battle game.

This module implements the game state update logic based on game events.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state properties.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._round_number: int = 1

    def update(self, collision_detected: Optional[bool]) -> None:
        """
        Update the game state based on events.
        
        This method modifies the game state according to the occurrence of
        collisions or other game events.
        
        Args:
            collision_detected: True if a collision was detected, False otherwise.
                                None if no collision detection was performed.
        """
        # Update score based on collision
        if collision_detected:
            self._score += 10
        
        # Check for game over conditions (simplified)
        if self._score >= 100:
            self._game_over = True
        
        # Increment round number
        self._round_number += 1
        
        # Print current state for debugging
        print(f"Score: {self._score}, Game Over: {self._game_over}, Round: {self._round_number}")