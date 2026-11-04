"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """
    Game state class for managing the overall game state.
    
    This class handles game state updates, score tracking, and game end conditions.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._score: int = 0
        self._game_over: bool = False
        self._max_score: int = 1000  # Game ends when score reaches this value

    def initialize(self) -> None:
        """
        Initialize the game state at the start of a new game.
        
        Resets score and game over status.
        """
        self._score = 0
        self._game_over = False

    def update_score(self, points: int) -> None:
        """
        Update the game score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._score += points
        # Check if game should end based on score
        if self._score >= self._max_score:
            self._game_over = True

    def update(self) -> None:
        """
        Update the game state during each frame.
        
        This method would typically handle state transitions and updates.
        For this implementation, it's a placeholder.
        """
        # Placeholder for any state updates needed each frame
        pass

    def should_end(self) -> bool:
        """
        Check if the game should end.
        
        Returns:
            bool: True if the game should end, False otherwise.
        """
        return self._game_over

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def get_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over