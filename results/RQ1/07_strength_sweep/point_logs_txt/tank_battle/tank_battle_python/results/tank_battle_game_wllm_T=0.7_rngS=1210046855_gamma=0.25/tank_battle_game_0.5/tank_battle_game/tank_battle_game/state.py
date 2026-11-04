"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class encapsulates the logic for tracking and updating the game's
    state information such as scores, round status, and game progress.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score, round number,
        and game over status.
        """
        self._score: int = 0
        self._round_number: int = 1
        self._game_over: bool = False
        self._winner: str = ""
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs necessary state updates such as:
        - Incrementing round numbers
        - Checking win/lose conditions
        - Updating scores based on game events
        
        In a more complex implementation, this would check for game end
        conditions and update scores based on player actions.
        """
        # Increment round number
        self._round_number += 1
        
        # Check for win condition (example logic)
        # In a real implementation, this would check actual game conditions
        if self._round_number > 10:
            self._game_over = True
            self._winner = "Player"
        
        # Example: Update score (in a real game, this would depend on events)
        self._score += 10
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over,
            "winner": self._winner
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        allowing for a new game to begin.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = ""