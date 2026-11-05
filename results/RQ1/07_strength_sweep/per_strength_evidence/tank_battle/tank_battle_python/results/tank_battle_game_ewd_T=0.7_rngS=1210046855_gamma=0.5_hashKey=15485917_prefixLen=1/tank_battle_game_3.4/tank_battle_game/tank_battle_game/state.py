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
        self._game_running: bool = True
        self._score: int = 0
        self._round_number: int = 1

    def update(self, collision_detected: Optional[bool]) -> None:
        """
        Update the game state based on events.
        
        This method modifies the game state in response to various events
        such as collisions, scoring, or round progression.
        
        Args:
            collision_detected: True if a collision was detected, False otherwise.
                                None indicates no collision detection was performed.
        """
        # Update score based on collision
        if collision_detected:
            self._score += 10
        
        # Check if game should end (simplified condition)
        if self._score >= 100:
            self._game_running = False
            
        # Increment round number (simplified)
        self._round_number += 1
        
        # Print current state for debugging
        print(f"Score: {self._score}, Round: {self._round_number}, Running: {self._game_running}")