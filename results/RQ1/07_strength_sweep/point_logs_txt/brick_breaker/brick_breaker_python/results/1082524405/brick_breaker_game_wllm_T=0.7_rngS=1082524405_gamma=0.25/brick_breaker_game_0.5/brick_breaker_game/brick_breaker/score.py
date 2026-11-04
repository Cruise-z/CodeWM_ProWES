"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and decreases when the ball
    is lost. The game ends when all bricks are destroyed (win) or when the
    player loses all lives (lose).
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of Brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Calculate points earned since last update
            new_destroyed = destroyed_count - self._bricks_destroyed
            points_earned = new_destroyed * 10  # Assuming 10 points per brick
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        """
        self._lives -= 1

    def add_points(self, points: int) -> None:
        """
        Add points to the player's score.
        
        Args:
            points: Number of points to add
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            int: Remaining lives
        """
        return self._lives

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            int: Number of destroyed bricks
        """
        return self._bricks_destroyed

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (player has no lives left).
        
        Returns:
            bool: True if player has no lives left, False otherwise
        """
        return self._lives <= 0

    def reset(self) -> None:
        """
        Reset the score and lives to their initial values.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0