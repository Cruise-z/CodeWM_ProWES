"""
Game state update module for the tank battle game.

This module implements the game state update logic
as specified in the game's domain model.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state dictionary with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, 
               collision_detected: Optional[bool] = None,
               projectile_destroyed: Optional[bool] = None) -> Dict[str, Any]:
        """
        Update the game state based on game events.
        
        Args:
            collision_detected: Whether a collision occurred (default: None)
            projectile_destroyed: Whether a projectile was destroyed (default: None)
            
        Returns:
            Updated game state dictionary
        """
        # Handle collision detection effects
        if collision_detected is True:
            self._game_state["lives"] -= 1
            if self._game_state["lives"] <= 0:
                self._game_state["game_over"] = True
                self._game_state["winner"] = "enemy"
        
        # Handle projectile destruction effects
        if projectile_destroyed is True:
            self._game_state["score"] += 10
        
        # Check win condition
        if self._game_state["score"] >= 100:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "player"
        
        return self._game_state.copy()
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Copy of the current game state dictionary
        """
        return self._game_state.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game progress and resets to starting conditions.
        """
        self._game_state = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "game_over": False,
            "winner": None
        }