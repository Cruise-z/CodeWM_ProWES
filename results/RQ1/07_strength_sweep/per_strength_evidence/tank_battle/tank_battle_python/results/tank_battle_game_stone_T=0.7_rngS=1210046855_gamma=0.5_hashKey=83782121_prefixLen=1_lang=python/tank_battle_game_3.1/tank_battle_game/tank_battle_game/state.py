"""
Game state update module for the tank battle game.

This module implements the State class with methods to update
the game state based on game events and conditions.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: str, **kwargs) -> None:
        """Update the game state based on a given event.
        
        Args:
            event: The type of event that occurred (e.g., "tank_hit", "projectile_destroyed").
            **kwargs: Additional data related to the event.
        """
        if event == "tank_hit":
            self._handle_tank_hit(kwargs.get("tank_id", 0))
        elif event == "projectile_destroyed":
            self._handle_projectile_destroyed()
        elif event == "round_end":
            self._handle_round_end()
        elif event == "game_over":
            self._handle_game_over(kwargs.get("winner", None))
    
    def _handle_tank_hit(self, tank_id: int) -> None:
        """Handle the event when a tank is hit.
        
        Args:
            tank_id: The identifier of the tank that was hit.
        """
        # Increment score when a tank is hit
        self._game_data["score"] += 10
        print(f"Tank {tank_id} was hit! Score: {self._game_data['score']}")
    
    def _handle_projectile_destroyed(self) -> None:
        """Handle the event when a projectile is destroyed."""
        # Increment score when a projectile is destroyed
        self._game_data["score"] += 5
        print(f"Projectile destroyed! Score: {self._game_data['score']}")
    
    def _handle_round_end(self) -> None:
        """Handle the end of a round."""
        self._game_data["round_number"] += 1
        print(f"Round {self._game_data['round_number']} ended")
    
    def _handle_game_over(self, winner: str) -> None:
        """Handle the end of the game.
        
        Args:
            winner: The name or identifier of the winning player/team.
        """
        self._game_data["game_over"] = True
        self._game_data["winner"] = winner
        print(f"Game over! Winner: {winner}")
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            "score": 0,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }
        print("Game state reset")