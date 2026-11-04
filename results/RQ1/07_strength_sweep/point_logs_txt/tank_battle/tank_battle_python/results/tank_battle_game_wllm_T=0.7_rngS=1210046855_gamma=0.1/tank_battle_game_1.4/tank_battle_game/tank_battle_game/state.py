"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional, Tuple


class State:
    """
    Game state class for managing the overall game state.
    
    This class handles game initialization, tracking game status,
    and updating the game state based on events like collisions.
    """

    def __init__(self, max_score: int = 100) -> None:
        """
        Initialize the game state.
        
        Args:
            max_score: Maximum score required to win the game
        """
        self._max_score = max_score
        self._score = 0
        self._game_over = False
        self._game_status = "playing"

    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Resets score and game over status.
        """
        self._score = 0
        self._game_over = False
        self._game_status = "playing"

    def update(self, collision_result: Optional[Tuple[float, float]]) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_result: Position tuple of collision point, or None if no collision
        """
        if collision_result is not None:
            # Increment score when a collision occurs
            self._score += 10
            
            # Check if game should end based on score
            if self._score >= self._max_score:
                self._game_over = True
                self._game_status = "won"

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            Boolean indicating whether the game is over
        """
        return self._game_over

    def get_game_status(self) -> str:
        """
        Get the current game status.
        
        Returns:
            String indicating the current game status ("playing", "won", "lost")
        """
        return self._game_status

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Integer representing the current game score
        """
        return self._score