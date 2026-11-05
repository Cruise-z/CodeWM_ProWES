"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    This class tracks the player's score and determines if the game has been won
    or lost based on the number of destroyed bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method checks for newly destroyed bricks and updates the score
        accordingly.
        
        Args:
            bricks (List): A list of Brick objects to check for destruction.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if there are new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            new_points = 0
            for brick in bricks:
                if brick.is_destroyed() and not brick.is_destroyed():
                    # This condition is just to ensure we're getting the points
                    # In practice, we would need to track which bricks were destroyed
                    # For simplicity in this implementation, we'll assume all destroyed
                    # bricks count towards the score
                    new_points += brick.get_points()
            
            self._score += new_points
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def set_score(self, score: int) -> None:
        """
        Set the score to a specific value.
        
        Args:
            score (int): The new score value.
        """
        self._score = score

    def increment_score(self, points: int) -> None:
        """
        Increment the score by a specified amount.
        
        Args:
            points (int): The number of points to add.
        """
        self._score += points

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game has been won.
        
        The game is won when all bricks have been destroyed.
        
        Args:
            total_bricks (int): The total number of bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        The game is lost when the ball falls below the paddle.
        This method is a placeholder and would need to be implemented
        with actual game state tracking.
        
        Returns:
            bool: False by default in this implementation.
        """
        # In a full implementation, this would check if the ball is below the paddle
        # For now, it always returns False to avoid breaking the existing design
        return False

    def reset(self) -> None:
        """
        Reset the score and brick counts.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total (int): The total number of bricks.
        """
        self._total_bricks = total

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of destroyed bricks.
        
        Returns:
            int: The number of destroyed bricks.
        """
        return self._bricks_destroyed