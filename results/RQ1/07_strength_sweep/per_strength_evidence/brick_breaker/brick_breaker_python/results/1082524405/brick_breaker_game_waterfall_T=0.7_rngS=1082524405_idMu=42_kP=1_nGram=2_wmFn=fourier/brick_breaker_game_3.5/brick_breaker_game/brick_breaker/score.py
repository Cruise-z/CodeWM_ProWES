"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class which manages the player's score
and determines game end conditions.
"""

class Score:
    """
    Tracks the player's score and game end conditions.
    
    The score increases when bricks are destroyed and determines
    whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score with points earned from destroying bricks.
        
        Args:
            points: Points to add to the current score
        """
        self._score += points
        self._bricks_destroyed += 1

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_winner(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loser(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when they run out of lives.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0