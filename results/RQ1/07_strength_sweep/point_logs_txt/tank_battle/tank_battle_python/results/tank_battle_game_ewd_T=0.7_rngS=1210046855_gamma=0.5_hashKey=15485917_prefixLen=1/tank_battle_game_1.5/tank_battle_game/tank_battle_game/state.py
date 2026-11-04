"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on events
such as collisions.
"""

from typing import Optional


class State:
    """Manages the game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state parameters.
        """
        self._score: int = 0
        self._game_over: bool = False

    def update(self, collision_result: Optional[bool]) -> None:
        """
        Update the game state based on the outcome of game events.
        
        Args:
            collision_result: Result of collision detection. 
                             None means no collision detected.
        """
        # If collision is detected, increase score
        if collision_result:
            self._score += 1
            
        # In a more complex game, this could include:
        # - Checking win/lose conditions
        # - Updating lives
        # - Managing level progression
        # For now, we just handle scoring
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
        
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over: True if the game should be marked as over, False otherwise.
        """
        self._game_over = game_over