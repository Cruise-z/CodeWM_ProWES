"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """
        Update the game state based on events or conditions.
        
        Args:
            event: Optional event name that triggered the state update
            **kwargs: Additional parameters that may affect state updates
        """
        # Handle different types of events
        if event == "projectile_hit":
            # Increase score when projectile hits something
            self._game_data["score"] += 10
            
        elif event == "tank_damage":
            # Decrease health when tank takes damage
            self._game_data["health"] -= 20
            
            # Check if tank is destroyed
            if self._game_data["health"] <= 0:
                self._game_data["health"] = 0
                self._game_data["game_over"] = True
                self._game_data["winner"] = "Enemy"
                
        elif event == "round_complete":
            # Advance to next round
            self._game_data["round"] += 1
            
        elif event == "game_won":
            # Mark game as won
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
            
        # Update with any additional kwargs
        for key, value in kwargs.items():
            if key in self._game_data:
                self._game_data[key] = value

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing all current game state data.
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game progress and resets to default starting conditions.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "round": 1,
            "game_over": False,
            "winner": None
        }