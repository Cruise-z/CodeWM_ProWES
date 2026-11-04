"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines when the player wins
or loses the game based on brick destruction and ball behavior.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class manages the score, checks win/loss conditions, and updates
    the score when bricks are destroyed.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update score if any bricks were destroyed since last update
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick destroyed
            self._score += 10 * (destroyed_count - self._bricks_destroyed)
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y >= screen_height

    def reset(self) -> None:
        """
        Reset the score and game state.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0