"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system and determines game win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    This class tracks the player's score, lives, and determines when the game
    is won or lost based on the destruction of bricks and remaining lives.
    """

    def __init__(self, initial_lives: int = 3) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_lives: Number of lives the player starts with (default: 3)
        """
        self._score = 0
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game state.
        
        This method calculates the score increase from destroyed bricks and
        updates the total bricks counter. It also checks if the player has
        won or lost the game.
        
        Args:
            bricks: List of Brick objects to check for destruction
        """
        # Count destroyed bricks and calculate score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if there are new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for destroyed bricks (10 points per brick)
            points = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points
            self._bricks_destroyed = destroyed_count
            
            # Update total bricks if not already set
            if self._total_bricks == 0:
                self._total_bricks = len(bricks)

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This method should be called when the ball goes below the paddle.
        """
        self._lives -= 1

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
            The number of remaining lives
        """
        return self._lives

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            The count of destroyed bricks
        """
        return self._bricks_destroyed

    def get_total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            The total number of bricks
        """
        return self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives left).
        
        Returns:
            True if the player has no lives remaining, False otherwise
        """
        return self._lives <= 0

    def is_game_won(self) -> bool:
        """
        Check if the player has won the game (all bricks destroyed).
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks

    def reset(self, initial_lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_lives: Number of lives to reset to (default: 3)
        """
        self._score = 0
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0