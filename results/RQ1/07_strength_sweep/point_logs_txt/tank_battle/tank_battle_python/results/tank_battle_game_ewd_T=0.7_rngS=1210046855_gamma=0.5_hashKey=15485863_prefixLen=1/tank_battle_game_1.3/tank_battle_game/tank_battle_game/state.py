"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, **kwargs) -> None:
        """
        Update the game state with new information.
        
        Args:
            **kwargs: Key-value pairs representing state changes to apply
        """
        # Update the internal game data with provided values
        for key, value in kwargs.items():
            if key in self._game_data:
                self._game_data[key] = value
            else:
                # Handle unknown keys gracefully - could raise an exception instead
                pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state data
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_data.get("game_over", False)
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current game score
        """
        return self._game_data.get("score", 0)
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._game_data.get("round", 1)
    
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: Name or identifier of the winning player/team
        """
        self._game_data["winner"] = winner
        self._game_data["game_over"] = True