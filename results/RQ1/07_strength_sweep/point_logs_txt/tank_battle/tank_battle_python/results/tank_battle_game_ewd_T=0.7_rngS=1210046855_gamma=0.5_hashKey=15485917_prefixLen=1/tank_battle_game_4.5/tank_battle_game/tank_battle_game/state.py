"""
Game state management module for the tank battle game.

This module implements the logic for updating the game state based on events
such as collisions, player actions, and game progression.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state properties including score, health, and game status.
        """
        self._score: int = 0
        self._health: int = 100
        self._game_over: bool = False
        self._round_complete: bool = False

    def update(self, collision_detected: Optional[bool]) -> None:
        """
        Update the game state based on events.
        
        This method processes various game events such as collisions and updates
        the internal state accordingly.
        
        Args:
            collision_detected (Optional[bool]): Indicates whether a collision was detected.
                                                True if collision occurred, False otherwise.
                                                None if collision detection is not applicable.
        """
        # Handle collision events
        if collision_detected:
            self._health -= 10
            self._score += 100
            
        # Check if game should end
        if self._health <= 0:
            self._game_over = True
            
        # Check if round is complete (simplified condition)
        if self._score >= 500:
            self._round_complete = True
            
        # Print current state for debugging purposes
        print(f"Current state - Score: {self._score}, Health: {self._health}, Game Over: {self._game_over}, Round Complete: {self._round_complete}")