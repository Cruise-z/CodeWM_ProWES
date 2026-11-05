"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on the current conditions and events in the game.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class encapsulates the logic for updating and maintaining the game state
    including scores, health, and other game-related information.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score, health, and other relevant parameters.
        """
        self._score: int = 0
        self._health: int = 100
        self._game_over: bool = False
        self._round_number: int = 1
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes the current game state and applies any necessary changes
        such as updating scores, health, or game over conditions.
        """
        # In a more complex implementation, this would check for game over conditions
        # and update scores based on player actions or enemy encounters
        # For now, we'll just increment the round number
        self._round_number += 1
        
        # Simulate health reduction (for demonstration purposes)
        if self._health > 0:
            self._health -= 1
        
        # Check if game should end
        if self._health <= 0:
            self._game_over = True
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state values.
        """
        return {
            "score": self._score,
            "health": self._health,
            "game_over": self._game_over,
            "round_number": self._round_number
        }
    
    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        
        This method resets all game state variables to their default values,
        effectively restarting the game.
        """
        self._score = 0
        self._health = 100
        self._game_over = False
        self._round_number = 1