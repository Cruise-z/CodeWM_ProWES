"""
Game state update module for the tank battle game.

This module implements the game state management logic,
which is a pure rule implementation in the game domain.
"""

from typing import Dict, Any


class State:
    """
    Game state manager for the tank battle game.
    
    This class handles the tracking and updating of game state information
    such as scores, round status, and game progression.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state including score, round number, and game status.
        """
        self._score: int = 0
        self._round: int = 1
        self._game_over: bool = False
        self._winner: str = ""
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method implements the core state update logic, which could include
        updating scores, checking win/lose conditions, and managing game progression.
        """
        # For simplicity, we'll just increment the round counter
        # In a real implementation, this would contain more complex state management
        self._round += 1
        
        # Example of updating score (could be based on collisions, kills, etc.)
        # For now, we'll just increment by 10 points per update
        self._score += 10
        
        # Example of checking game over condition
        # In a real implementation, this might check lives, time limits, etc.
        if self._round > 10:
            self._game_over = True
            self._winner = "Player"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return {
            "score": self._score,
            "round": self._round,
            "game_over": self._game_over,
            "winner": self._winner
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        effectively starting a new game.
        """
        self._score = 0
        self._round = 1
        self._game_over = False
        self._winner = ""