"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the game state updates and tracking."""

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
        Update the game state based on current events.
        
        Args:
            collision_detected: Whether a collision occurred between tank and projectile
            projectile_fired: Whether a projectile was fired
            tank_destroyed: Whether the tank was destroyed
        """
        # Update score if collision detected
        if collision_detected:
            self._game_data["score"] += 10
            
        # Update health if tank destroyed
        if tank_destroyed:
            self._game_data["health"] -= 25
            if self._game_data["health"] <= 0:
                self._game_data["game_over"] = True
                self._game_data["winner"] = "Enemy"
                
        # Update round number if projectile fired
        if projectile_fired:
            self._game_data["round_number"] += 1
            
        # In a more complex implementation, this could trigger additional state changes
        # such as spawning new enemies, updating UI elements, etc.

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

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_data.get("game_over", False)

    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            The winner of the game, or None if no winner yet
        """
        return self._game_data.get("winner")