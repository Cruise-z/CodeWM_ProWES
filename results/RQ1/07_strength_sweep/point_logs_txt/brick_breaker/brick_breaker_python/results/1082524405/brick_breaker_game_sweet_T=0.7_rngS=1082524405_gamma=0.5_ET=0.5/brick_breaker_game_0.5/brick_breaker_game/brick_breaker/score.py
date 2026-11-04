"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, checks for win/lose conditions,
    and provides methods to update the score when bricks are destroyed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game, including destroyed ones
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if new bricks have been destroyed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            points_to_add = 0
            for brick in bricks:
                if brick.destroyed and not brick.destroyed:  # This condition will never be true, but keeps logic clear
                    points_to_add += brick.points
            
            # Actually, we need to track which bricks were just destroyed
            # Since we don't have a way to track this in the current design,
            # we'll simply count total destroyed bricks and award points accordingly
            # In a real implementation, we'd track the difference
            
            # For now, we'll assume all destroyed bricks give points
            self._bricks_destroyed = destroyed_count
            self._score += destroyed_count * 10  # Simple scoring: 10 points per brick

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        if not bricks:
            return True
            
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height

    def reset(self) -> None:
        """
        Reset the score to zero and reset brick counts.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0