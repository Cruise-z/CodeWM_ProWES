"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any


class State:
    """Handles updating and managing the overall game state."""
    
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
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically check for win/lose conditions,
        update scores, manage round transitions, and handle game flow.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, scoring, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, state_data: Dict[str, Any]) -> None:
        """
        Set the game state to the provided data.
        
        Args:
            state_data: A dictionary containing game state information to set.
        """
        self._game_data.update(state_data)
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data["score"] += points
    
    def next_round(self) -> None:
        """
        Advance to the next game round.
        """
        self._game_data["round"] += 1
    
    def end_game(self, winner: str = None) -> None:
        """
        End the current game.
        
        Args:
            winner: Optional name of the winning player/team.
        """
        self._game_data["game_over"] = True
        self._game_data["winner"] = winner