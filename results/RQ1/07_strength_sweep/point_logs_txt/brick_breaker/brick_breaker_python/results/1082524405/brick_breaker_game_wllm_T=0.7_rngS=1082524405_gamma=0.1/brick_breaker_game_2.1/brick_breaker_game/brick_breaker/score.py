"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and overall game state management based on the game rules.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    This class tracks the player's score, determines win/lose conditions,
    and manages the game state based on brick destruction and ball loss.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0
        self._game_won = False
        self._game_lost = False

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game state.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed since last update
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            points = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points
            self._bricks_destroyed = destroyed_count
            
            # Check for win condition
            if self._bricks_destroyed >= self._max_bricks and self._max_bricks > 0:
                self._game_won = True

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._game_won

    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Returns:
            True if the game is lost, False otherwise
        """
        return self._game_lost

    def set_game_lost(self) -> None:
        """
        Mark the game as lost.
        """
        self._game_lost = True

    def reset(self) -> None:
        """
        Reset the score and game state.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._game_won = False
        self._game_lost = False