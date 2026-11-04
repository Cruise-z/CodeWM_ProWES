"""
Game state update module for the tank battle game.

This module implements the game state management logic,
including tracking game status and updating game conditions.
"""

from typing import List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the overall game state, including tracking whether
    the game is running, managing game events, and updating game conditions.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._running = True
        self._score = 0
        self._game_over = False

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs all necessary state updates for the current frame,
        such as checking game over conditions and updating scores.
        """
        # In a more complex implementation, this might check for win/lose conditions
        # or update score based on game events
        
        # For now, we'll just ensure the game continues running
        pass

    def is_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            True if the game is running, False otherwise
        """
        return self._running

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._score

    def increase_score(self, amount: int) -> None:
        """
        Increase the game score by the specified amount.
        
        Args:
            amount: Score increment value
        """
        self._score += amount

    def set_game_over(self) -> None:
        """
        Set the game state to over.
        """
        self._game_over = True
        self._running = False

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over