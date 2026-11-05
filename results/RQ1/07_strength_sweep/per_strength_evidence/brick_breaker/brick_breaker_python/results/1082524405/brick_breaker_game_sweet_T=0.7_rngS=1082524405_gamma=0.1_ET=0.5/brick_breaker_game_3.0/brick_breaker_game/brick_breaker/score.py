"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and overall game state management.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    This class tracks the current score, determines win/lose conditions,
    and provides methods for updating the score based on game events.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._game_won = False
        self._game_lost = False

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    @property
    def game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if game is won, False otherwise
        """
        return self._game_won

    @property
    def game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Returns:
            True if game is lost, False otherwise
        """
        return self._game_lost

    def update(self, points: int, bricks_remaining: int, balls_remaining: int) -> None:
        """
        Update the score based on game events.
        
        Args:
            points: Points to add to the score
            bricks_remaining: Number of bricks left in the game
            balls_remaining: Number of balls remaining
        """
        # Add points to the score
        self._score += points
        
        # Check win condition: all bricks destroyed
        if bricks_remaining <= 0:
            self._game_won = True
            
        # Check lose condition: no balls remaining
        if balls_remaining <= 0:
            self._game_lost = True

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._score = 0
        self._game_won = False
        self._game_lost = False