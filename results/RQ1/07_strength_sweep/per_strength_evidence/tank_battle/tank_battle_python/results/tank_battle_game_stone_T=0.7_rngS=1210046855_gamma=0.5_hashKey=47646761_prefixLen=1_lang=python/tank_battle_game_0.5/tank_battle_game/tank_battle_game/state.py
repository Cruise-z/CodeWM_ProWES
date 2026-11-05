"""
Game state update module for the tank battle game.

This module implements the game state management logic, handling updates
to the overall game state based on events and actions.
"""

from typing import Dict, Any


class State:
    """
    Game state management class for the tank battle game.
    
    This class encapsulates the game's state and provides methods to update
    and manage various aspects of the game state such as scores, health,
    and game progress.
    """

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including scores, health,
        and other relevant game properties.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method processes any changes to the game state that occur
        during a game tick, such as score updates, health changes,
        or round progression.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on collisions, player actions, etc.
        # For now, we'll just print a message to indicate the state was updated
        print("Game state updated")
        
        # Example of updating game data (this would be more complex in reality)
        self._game_data["score"] += 10  # Simple scoring mechanism
        
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: A dictionary containing the new game state data.
        """
        self._game_data.update(new_state)
    
    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        
        This method restores all game state variables to their default values,
        effectively restarting the game.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_data.get("game_over", False)
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score value.
        """
        return self._game_data.get("score", 0)
    
    def get_health(self) -> int:
        """
        Get the current health value.
        
        Returns:
            int: The current health value.
        """
        return self._game_data.get("health", 100)
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._game_data.get("round", 1)
    
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: Name or identifier of the winning player/team.
        """
        self._game_data["winner"] = winner
        self._game_data["game_over"] = True