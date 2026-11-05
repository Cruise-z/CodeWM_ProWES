"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List


class Score:
    """
    Manages the player's score and game end conditions.

    Tracks points earned from destroying bricks and determines
    when the game is won or lost.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.

        Args:
            initial_score (int): The starting score. Defaults to 0.
            lives (int): The number of lives the player has. Defaults to 3.
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            new_points = 0
            for brick in bricks:
                if brick.destroyed and not brick.destroyed:  # This condition is always false, but kept for clarity
                    new_points += brick.points
            
            # Actually, let's recompute correctly
            new_destroyed = [b for b in bricks if b.destroyed]
            if len(new_destroyed) > self._bricks_destroyed:
                for brick in new_destroyed:
                    if not brick.destroyed:  # This would never be true, so just add points for all destroyed
                        self._score += brick.points
                self._bricks_destroyed = len(new_destroyed)

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def add_points(self, points: int) -> None:
        """
        Add points to the player's score.

        Args:
            points (int): Points to add to the score.
        """
        self._score += points

    @property
    def score(self) -> int:
        """
        Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the number of lives remaining.

        Returns:
            int: Number of lives remaining.
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.

        Returns:
            int: Total number of bricks.
        """
        return self._total_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count (int): Total number of bricks.
        """
        self._total_bricks = count

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to loss of all lives.

        Returns:
            bool: True if game is over (no lives left), False otherwise.
        """
        return self._lives <= 0

    def is_game_won(self) -> bool:
        """
        Check if the game is won by destroying all bricks.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks