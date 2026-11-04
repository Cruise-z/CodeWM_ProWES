"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the scoring system and determines when the player wins
or loses based on the game state.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the score and game state conditions for the Brick Breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score manager.

        Args:
            initial_score (int): The starting score for the game.
        """
        self._score = initial_score
        self._lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            int: The number of remaining lives.
        """
        return self._lives

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks and check win/lose conditions.

        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_bricks = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score (10 points per destroyed brick)
        self._score = destroyed_bricks * 10
        
        # Check if all bricks are destroyed (win condition)
        if all(brick.destroyed for brick in bricks):
            self._score += 100  # Bonus for clearing all bricks

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).

        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._lives <= 0

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won (all bricks destroyed).

        Args:
            bricks (List[Brick]): List of all bricks in the game.

        Returns:
            bool: True if player has won, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)