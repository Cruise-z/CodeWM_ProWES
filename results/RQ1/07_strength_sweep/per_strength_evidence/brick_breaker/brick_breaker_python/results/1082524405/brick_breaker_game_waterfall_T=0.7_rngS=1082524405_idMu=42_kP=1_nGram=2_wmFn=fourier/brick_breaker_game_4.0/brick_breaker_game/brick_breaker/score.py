"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines when the player wins
or loses the game based on brick destruction and ball behavior.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class manages the score, win/loss conditions, and provides methods
    to update the score based on game events.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._game_won = False
        self._game_lost = False

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def set_game_won(self) -> None:
        """
        Set the game state to won.
        
        This method should be called when all bricks have been destroyed.
        """
        self._game_won = True

    def set_game_lost(self) -> None:
        """
        Set the game state to lost.
        
        This method should be called when the ball falls below the paddle.
        """
        self._game_lost = True

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if the game was won, False otherwise
        """
        return self._game_won

    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Returns:
            True if the game was lost, False otherwise
        """
        return self._game_lost

    def reset(self) -> None:
        """
        Reset the score and game state.
        
        This resets the score to zero and marks the game as neither won nor lost.
        """
        self._score = 0
        self._game_won = False
        self._game_lost = False