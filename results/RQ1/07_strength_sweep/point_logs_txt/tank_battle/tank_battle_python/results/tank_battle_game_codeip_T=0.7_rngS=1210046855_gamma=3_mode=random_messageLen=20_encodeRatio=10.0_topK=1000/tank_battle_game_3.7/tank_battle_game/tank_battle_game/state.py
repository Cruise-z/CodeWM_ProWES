"""
Game state management module for the tank battle game.

This module implements the game state update logic for the game.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method updates various game state variables such as score,
        round number, and game over status. In a more complex implementation,
        this would include checking win/lose conditions and updating UI elements.
        """
        # Increment the round counter
        self._game_data["round"] += 1
        
        # Simulate score increase (in a real game, this would depend on player actions)
        self._game_data["score"] += 10
        
        # Check for game over condition (simplified example)
        if self._game_data["round"] > 10:
            self._game_data["game_over"] = True
        
        # Print current game state for demonstration
        print(f"Updated game state: {self._game_data}")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        effectively starting a new game.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False
        }
        print("Game state reset to initial values")