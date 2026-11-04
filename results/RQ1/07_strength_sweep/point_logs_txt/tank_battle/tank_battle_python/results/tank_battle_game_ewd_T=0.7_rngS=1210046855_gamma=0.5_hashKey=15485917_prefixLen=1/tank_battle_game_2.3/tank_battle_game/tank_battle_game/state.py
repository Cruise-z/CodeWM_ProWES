"""
Game state management module for the tank battle game.

This module implements the game state update logic based on game events.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
        """
        self._game_over: bool = False
        self._score: int = 0
        self._round_number: int = 1
    
    def update(self, collision_result: Optional[bool]) -> None:
        """
        Update the game state based on the outcome of a game event.
        
        Args:
            collision_result: Indicates whether a collision occurred.
                              True if collision occurred, False if no collision,
                              None if invalid input.
        """
        # Handle collision result to update score and game status
        if collision_result is True:
            # Collision occurred - increase score
            self._score += 10
        elif collision_result is False:
            # No collision - do nothing to score
            pass
        # If collision_result is None, ignore the update
        
        # Check for game over conditions (simplified example)
        # In a real game, this might check for player health, round limits, etc.
        if self._score >= 100:
            self._game_over = True
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score.
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._round_number
    
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1