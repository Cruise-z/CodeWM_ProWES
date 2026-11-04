"""
Score tracking and game state management for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions based on game progress.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines game over conditions
    based on brick destruction and lives remaining.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score with an optional starting value.
        
        Args:
            initial_value: The initial score value (default: 0)
        """
        self._value = initial_value
        self._lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value

    @property
    def lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            The number of lives remaining
        """
        return self._lives

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        
        This method should be called when the ball is lost.
        """
        self._lives -= 1

    def is_game_over(self, bricks: list) -> bool:
        """
        Determine if the game is over based on lives and bricks.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if game is over (no lives left or all bricks destroyed), False otherwise
        """
        # Game is over if no lives remain
        if self._lives <= 0:
            return True
            
        # Game is over if all bricks are destroyed
        for brick in bricks:
            if brick.alive:
                return False
                
        return True

    def is_win(self, bricks: list) -> bool:
        """
        Determine if the player has won the game.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed and player has lives, False otherwise
        """
        # Player wins if all bricks are destroyed and lives remain
        if self._lives > 0:
            for brick in bricks:
                if brick.alive:
                    return False
            return True
            
        return False