"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and win/loss conditions for the game.
"""

class Score:
    """
    Represents the scoring system in the Brick Breaker game.

    This class manages the player's score and determines game end conditions
    based on brick destruction and lives remaining.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.

        Args:
            initial_score (int): Starting score for the game (default: 0).
            lives (int): Number of lives the player starts with (default: 3).
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int = 10) -> None:
        """
        Update the player's score.

        Args:
            points (int): Points to add to the current score (default: 10).
        """
        self._score += points

    def decrease_lives(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the number of lives remaining.

        Returns:
            int: The number of lives remaining.
        """
        return self._lives

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.

        Args:
            count (int): Total number of bricks in the level.
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            bool: True if no lives remain, False otherwise.
        """
        return self._lives <= 0

    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and lives to initial values.

        Args:
            initial_score (int): Starting score for the game (default: 0).
            lives (int): Number of lives the player starts with (default: 3).
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0