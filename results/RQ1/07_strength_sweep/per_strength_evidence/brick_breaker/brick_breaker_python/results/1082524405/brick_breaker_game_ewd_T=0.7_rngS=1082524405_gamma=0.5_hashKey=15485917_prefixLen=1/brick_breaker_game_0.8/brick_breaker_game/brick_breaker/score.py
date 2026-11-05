"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles score updates, win/loss conditions, and game end states.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._game_over = False
        self._win = False

    def update(self, points: int) -> None:
        """
        Update the player's score by adding the specified points.
        
        Args:
            points: Points to add to the current score
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._score

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over: True if the game should end, False otherwise
        """
        self._game_over = game_over

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def set_win(self, win: bool) -> None:
        """
        Set the win state.
        
        Args:
            win: True if the player has won, False otherwise
        """
        self._win = win

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if the player has won, False otherwise
        """
        return self._win

    def check_win_condition(self, bricks: List['Brick']) -> bool:
        """
        Check if all bricks have been destroyed to determine a win.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        for brick in bricks:
            if not brick.destroyed:
                return False
        return True