"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, 
               collision_detected: bool = False,
               projectile_fired: bool = False,
               tank_moved: bool = False) -> None:
        """
        Update the game state based on current game events.
        
        Args:
            collision_detected: Flag indicating if a collision occurred
            projectile_fired: Flag indicating if a projectile was fired
            tank_moved: Flag indicating if the tank moved
        """
        # Increment score if a collision was detected
        if collision_detected:
            self._game_data["score"] += 10
        
        # Update round counter (simplified logic)
        if projectile_fired:
            self._game_data["round"] += 1
        
        # Update game over condition (simplified)
        if self._game_data["score"] >= 100:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
        
        # Update tank movement status
        if tank_moved:
            self._game_data["last_action"] = "tank_moved"
    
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
        return self._game_data["game_over"]
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Name of the winner if game is over, None otherwise
        """
        return self._game_data["winner"]
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
        """
        return self._game_data["score"]
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._game_data["round"]