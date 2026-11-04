"""
Game state update module for the tank battle game.

This module implements the game state management logic,
including tracking game status and updating game conditions.
"""

from typing import Optional


class State:
    """
    Game state class for managing the overall game conditions.
    
    This class encapsulates the game's current state and provides
    methods to update and query game status.
    """

    def __init__(self) -> None:
        """Initialize the game state."""
        self._running = True
        self._score = 0

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs necessary updates to the game state
        such as scoring, win/lose conditions, etc.
        """
        # In a more complex implementation, this might check for win/lose conditions
        # or update scores based on game events
        
        # For now, we'll just ensure the game continues running
        pass

    def is_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            True if the game is running, False otherwise
        """
        return self._running

    def set_running(self, running: bool) -> None:
        """
        Set the running state of the game.
        
        Args:
            running: True to continue running, False to stop
        """
        self._running = running

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game
        """
        return self._score

    def add_score(self, points: int) -> None:
        """
        Add points to the current game score.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points