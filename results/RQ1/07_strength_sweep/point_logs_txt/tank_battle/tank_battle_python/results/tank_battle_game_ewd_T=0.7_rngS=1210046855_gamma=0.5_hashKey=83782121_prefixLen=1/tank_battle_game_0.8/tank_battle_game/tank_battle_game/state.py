"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any, Optional


class State:
    """Handles game state management and updates."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, action: Optional[str] = None) -> Dict[str, Any]:
        """
        Update the game state based on the given action.
        
        Args:
            action: Optional action to trigger state changes
            
        Returns:
            Current game state as a dictionary
        """
        # Process different actions that might affect game state
        if action == "hit_target":
            self._game_data["score"] += 10
        elif action == "take_damage":
            self._game_data["health"] -= 10
            if self._game_data["health"] <= 0:
                self._game_data["game_over"] = True
                self._game_data["winner"] = "enemy"
        elif action == "level_up":
            self._game_data["level"] += 1
            self._game_data["health"] = min(100, self._game_data["health"] + 20)
        elif action == "win":
            self._game_data["game_over"] = True
            self._game_data["winner"] = "player"
        
        # Return current state
        return self._game_data.copy()
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Current game state as a dictionary
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_data["game_over"]
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Winner of the game ("player" or "enemy"), or None if no winner yet
        """
        return self._game_data["winner"]