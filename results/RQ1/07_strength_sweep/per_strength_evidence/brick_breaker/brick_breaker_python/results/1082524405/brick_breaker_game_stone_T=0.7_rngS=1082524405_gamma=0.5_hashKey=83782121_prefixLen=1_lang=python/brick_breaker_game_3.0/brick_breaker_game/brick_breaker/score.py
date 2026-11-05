"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/loss conditions
based on the number of destroyed bricks.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game state in the Brick Breaker game.
    
    This class tracks the player's score and determines when the game
    has been won or lost based on brick destruction.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score for the game (default: 0).
        """
        self._score = initial_score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method calculates the total points from all destroyed bricks
        and adds them to the current score.
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
        """
        for brick in bricks:
            if brick.is_destroyed():
                self._score += brick.get_points()

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_game_lost(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been lost.
        
        For this implementation, the game is considered lost when no bricks remain,
        though typically this would involve checking for lives or ball loss.
        This method is included for completeness and potential future extension.
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
            
        Returns:
            bool: True if the game is lost, False otherwise.
        """
        # In a typical brick breaker game, losing might be determined by
        # ball loss or lives, but for now we'll consider it lost when no bricks
        # exist at all (though this is more of an edge case)
        return len(bricks) == 0 and not self.is_game_won(bricks)