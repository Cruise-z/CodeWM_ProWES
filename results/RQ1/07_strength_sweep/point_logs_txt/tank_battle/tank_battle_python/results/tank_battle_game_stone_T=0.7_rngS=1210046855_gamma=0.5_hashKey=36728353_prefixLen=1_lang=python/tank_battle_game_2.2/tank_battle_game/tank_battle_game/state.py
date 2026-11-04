"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on events and changes in the game world.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }

    def update(self, 
               collision_detected: bool = False,
               projectile_fired: bool = False,
               tank_destroyed: bool = False) -> None:
        """
        Update the game state based on current game events.
        
        Args:
            collision_detected: Flag indicating if a collision occurred
            projectile_fired: Flag indicating if a projectile was fired
            tank_destroyed: Flag indicating if a tank was destroyed
        """
        # Update score based on events
        if collision_detected:
            self._game_data["score"] += 10
            
        if projectile_fired:
            self._game_data["score"] += 1
            
        # Update health if tank was destroyed
        if tank_destroyed:
            self._game_data["health"] -= 25
            if self._game_data["health"] <= 0:
                self._game_data["game_over"] = True
                self._game_data["winner"] = "Enemy"
                
        # Increment round number periodically
        if collision_detected or projectile_fired:
            self._game_data["round_number"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing all current game state data
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }

    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: Name or identifier of the winning player/team
        """
        self._game_data["game_over"] = True
        self._game_data["winner"] = winner

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_data["game_over"]

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current game score
        """
        return self._game_data["score"]

    def get_health(self) -> int:
        """
        Get the current health.
        
        Returns:
            Current health value
        """
        return self._game_data["health"]