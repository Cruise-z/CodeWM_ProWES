"""
Score tracking and game state rules for the Brick Breaker game.

This module handles the scoring system and determines win/lose conditions
based on the game state.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._game_over = False
        self._win = False

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the number of remaining lives.

        Returns:
            Number of lives remaining
        """
        return self._lives

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.

        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    @property
    def win(self) -> bool:
        """
        Check if the player has won.

        Returns:
            True if player has won, False otherwise
        """
        return self._win

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks and check game state.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10
        
        # Check win condition: all bricks destroyed
        if all(brick.destroyed for brick in bricks):
            self._win = True
            
        # Check lose condition: no lives left
        if self._lives <= 0:
            self._game_over = True

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This should be called when the ball falls below the paddle.
        """
        self._lives -= 1
        if self._lives <= 0:
            self._game_over = True

    def reset(self) -> None:
        """
        Reset the score, lives, and game state to initial values.
        """
        self._score = 0
        self._lives = 3
        self._game_over = False
        self._win = False