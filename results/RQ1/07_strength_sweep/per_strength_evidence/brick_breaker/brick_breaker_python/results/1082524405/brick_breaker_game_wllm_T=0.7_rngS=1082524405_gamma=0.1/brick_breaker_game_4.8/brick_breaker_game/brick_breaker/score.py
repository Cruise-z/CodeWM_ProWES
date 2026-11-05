"""
Score tracking and game state rules for the Brick Breaker game.

This module handles the scoring system and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Manages the game score and win/lose conditions.
    
    Tracks points earned from destroying bricks and determines if the
    player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3) -> None:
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

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This method should be called when the ball falls below the paddle.
        """
        self._lives -= 1

    def add_bricks(self, count: int) -> None:
        """
        Add bricks to track for win condition.
        
        Args:
            count: Number of bricks to add to the total count
        """
        self._total_bricks += count

    def destroy_brick(self) -> None:
        """
        Record that a brick has been destroyed.
        
        This updates both the bricks destroyed counter and the score.
        """
        self._bricks_destroyed += 1
        self.update()

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            The number of lives remaining
        """
        return self._lives

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            The number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
        Returns:
            True if the player has no lives remaining, False otherwise
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        
        This resets the score, lives, and brick counters.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0