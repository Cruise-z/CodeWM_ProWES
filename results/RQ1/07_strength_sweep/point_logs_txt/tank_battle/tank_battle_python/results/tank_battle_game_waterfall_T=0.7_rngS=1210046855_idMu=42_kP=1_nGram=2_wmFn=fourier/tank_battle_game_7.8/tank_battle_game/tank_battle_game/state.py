"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """
    Game state class managing the overall game progress and scoring.
    
    This class handles game state updates, initialization, and game over conditions.
    """
    
    def __init__(self, score: int = 0, game_over: bool = False) -> None:
        """
        Initialize the game state with default or specified values.
        
        Args:
            score (int): Initial score of the game. Defaults to 0.
            game_over (bool): Initial game over status. Defaults to False.
        """
        self._score: int = score
        self._game_over: bool = game_over
    
    def initialize(self) -> None:
        """
        Initialize the game state at the start of a new game.
        
        Resets the score to zero and sets game over status to False.
        """
        self._score = 0
        self._game_over = False
    
    def update(self, projectile: Optional[object] = None) -> None:
        """
        Update the game state based on game events.
        
        Args:
            projectile (Optional[object]): The projectile involved in the update.
                                           Used to determine score changes.
        """
        # For now, we simply increase the score when a projectile hits something
        # In a more complex implementation, this could include scoring for kills,
        # destruction of obstacles, etc.
        if projectile is not None:
            self._score += 10
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): New game over status.
        """
        self._game_over = game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score