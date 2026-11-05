"""
Game state update module for the tank battle game.

This module implements the logic for updating game state based on events
such as collisions.
"""

from typing import Optional


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the updating of game state based on various events
    like collisions between game entities.
    """

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        """
        self._game_over = False
        self._score = 0

    def update(self, collision_detected: Optional[bool] = False) -> None:
        """
        Update the game state based on the given event.
        
        Args:
            collision_detected: Indicates whether a collision was detected
        """
        if collision_detected:
            self._score += 10
            # In a more complex game, this might trigger game over conditions
            # or other state changes based on collision events
            
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current game score
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over: True to set game over, False to unset
        """
        self._game_over = game_over