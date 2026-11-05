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
                # Add points for new bricks destroyed
                for brick in new_destroyed:
                    if not brick.destroyed:  # This is a logic error in previous version
                        self._score += brick.points
                        self._bricks_destroyed += 1
                # The above logic was flawed, let's fix it properly below
                # But since this is a pure function, we'll need to count correctly
                # Let's just track the total destroyed bricks properly
        
        # Better implementation
        self._bricks_destroyed = destroyed_count
        self._score = sum(brick.points for brick in bricks if brick.destroyed)

    def lose_life(self) -> None:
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

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            int: The number of bricks destroyed.
        """
        return self._bricks_destroyed

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count (int): Total number of bricks.
        """
        self._total_bricks = count

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.

        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.

        Returns:
            bool: True if no lives remain, False otherwise.
        """
        return self._lives <= 0