"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/lose conditions based on game progress.
"""

from typing import List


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
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            Remaining lives count
        """
        return self._lives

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

    def update(self, points: int = 10, brick_destroyed: bool = False, ball_missed: bool = False) -> None:
        """
        Update the score based on game events.

        Args:
            points: Points to add for brick destruction (default: 10)
            brick_destroyed: Whether a brick was destroyed (default: False)
            ball_missed: Whether the ball was missed by the paddle (default: False)
        """
        if brick_destroyed:
            self._score += points
        elif ball_missed:
            self._lives -= 1
            if self._lives <= 0:
                self._game_lost = True

    def check_win_condition(self, bricks: List) -> None:
        """
        Check if all bricks have been destroyed to determine win condition.

        Args:
            bricks: List of brick objects to check
        """
        if all(brick.destroyed for brick in bricks):
            self._game_won = True

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._score = 0
        self._lives = 3
        self._game_won = False
        self._game_lost = False