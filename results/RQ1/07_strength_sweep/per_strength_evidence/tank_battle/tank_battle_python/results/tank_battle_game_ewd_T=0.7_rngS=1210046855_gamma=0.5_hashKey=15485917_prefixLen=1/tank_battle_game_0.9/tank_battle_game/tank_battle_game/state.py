"""
Game state update module for the tank battle game.

This module implements the game state update logic based on game events.
"""

from typing import Optional


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating the game state based on various game events
    such as collisions, scoring, etc.
    """

    def __init__(self) -> None:
        """
        Initialize the game state.
        """
        self._score = 0
        self._game_over = False

    def update(self, collision_detected: Optional[bool] = None) -> None:
        """
        Update the game state based on events.
        
        Args:
            collision_detected: Optional boolean indicating if a collision occurred.
                              If None, no state change occurs.
        """
        if collision_detected is True:
            # Increment score when collision is detected
            self._score += 10
        elif collision_detected is False:
            # No action needed for no collision
            pass
        # If collision_detected is None, no state change occurs

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer.
        """
        return self._score

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over: Boolean indicating if the game should be marked as over.
        """
        self._game_over = game_over

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._game_over = False