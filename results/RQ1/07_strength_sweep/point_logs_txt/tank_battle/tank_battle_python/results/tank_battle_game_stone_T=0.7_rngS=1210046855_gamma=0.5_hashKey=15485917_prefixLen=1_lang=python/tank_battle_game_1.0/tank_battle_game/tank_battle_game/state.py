"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of game information such as scores, health, and round status.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state and its updates.
    
    This class encapsulates the game's dynamic information including player
    scores, health points, and round status, updating them according to game rules.
    """

    def __init__(self, initial_state: Dict[str, Any] = None) -> None:
        """
        Initialize the game state with optional initial values.
        
        Args:
            initial_state: A dictionary containing initial game state values.
                           If None, default values are used.
        """
        if initial_state is None:
            initial_state = {}
            
        self._game_data = {
            "score": initial_state.get("score", 0),
            "health": initial_state.get("health", 100),
            "round_number": initial_state.get("round_number", 1),
            "game_over": initial_state.get("game_over", False)
        }

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method applies game rules to modify the state, such as updating
        scores, reducing health, or advancing rounds.
        """
        # In a real implementation, this would contain complex game logic
        # For now, we'll just print a message to indicate state update
        print(f"Updating game state: {self._game_data}")
        
        # Example state update logic
        # Increment score (this would normally depend on game events)
        self._game_data["score"] += 10
        
        # Reduce health slightly (simulating damage over time)
        self._game_data["health"] = max(0, self._game_data["health"] - 1)
        
        # Advance round if health reaches zero
        if self._game_data["health"] <= 0:
            self._game_data["round_number"] += 1
            self._game_data["health"] = 100
            self._game_data["game_over"] = self._game_data["round_number"] > 5

    def get_state(self) -> Dict[str, Any]:
        """
        Retrieve the current game state.
        
        Returns:
            A dictionary containing all current game state information.
        """
        return self._game_data.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to new values.
        
        Args:
            new_state: A dictionary containing new game state values.
        """
        self._game_data.update(new_state)