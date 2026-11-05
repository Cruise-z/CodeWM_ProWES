"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which handles scoring logic,
checking win/lose conditions, and managing the game state based on score.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    The Score class tracks the player's points, checks for win/lose conditions,
    and determines when the game should end based on brick destruction and lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            lives (int): Number of lives the player starts with, defaults to 3
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game conditions.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
        # Update total bricks count if needed
        if self._total_bricks == 0:
            self._total_bricks = len(bricks)
            
    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        
        This method is called when the ball falls below the paddle.
        """
        self._lives -= 1
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def get_lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            int: Number of lives remaining
        """
        return self._lives
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
        Returns:
            bool: True if game is over (no lives left), False otherwise
        """
        return self._lives <= 0
        
    def is_win(self) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks
        
    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            lives (int): Number of lives to reset to, defaults to 3
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0