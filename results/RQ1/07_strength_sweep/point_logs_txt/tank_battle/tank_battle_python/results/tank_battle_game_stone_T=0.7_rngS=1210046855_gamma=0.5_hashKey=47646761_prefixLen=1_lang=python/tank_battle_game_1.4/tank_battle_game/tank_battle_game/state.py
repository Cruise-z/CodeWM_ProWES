"""
Game state update module for the tank battle game.

This module implements the game state management logic,
which is a pure rule implementation in the game domain.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class handles the tracking and updating of game state variables
    such as scores, health, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including player scores, health,
        and game status indicators.
        """
        self._game_data: Dict[str, Any] = {
            "player_score": 0,
            "enemy_score": 0,
            "player_health": 100,
            "enemy_health": 100,
            "game_status": "playing",  # Can be "playing", "paused", "ended"
            "round_number": 1
        }
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs state transitions and updates based on
        game events such as collisions, scoring, and health changes.
        """
        # In a full implementation, this would:
        # 1. Check for win/lose conditions
        # 2. Update scores based on collisions
        # 3. Modify health values
        # 4. Update round numbers
        # 5. Change game status if needed
        
        # For now, we'll just print a message to indicate the action occurred
        print("Game state updated")
        
        # Simulate a simple state update
        if self._game_data["player_health"] <= 0:
            self._game_data["game_status"] = "ended"
        elif self._game_data["enemy_health"] <= 0:
            self._game_data["game_status"] = "ended"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Retrieve the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to new values.
        
        Args:
            new_state (Dict[str, Any]): A dictionary containing new game state data.
        """
        self._game_data.update(new_state)
    
    def increment_player_score(self, points: int) -> None:
        """
        Increment the player's score by the specified amount.
        
        Args:
            points (int): The number of points to add to the player's score.
        """
        self._game_data["player_score"] += points
    
    def decrement_player_health(self, damage: int) -> None:
        """
        Decrease the player's health by the specified amount.
        
        Args:
            damage (int): The amount of damage to inflict on the player.
        """
        self._game_data["player_health"] = max(0, self._game_data["player_health"] - damage)
    
    def increment_round(self) -> None:
        """
        Increment the current round number.
        """
        self._game_data["round_number"] += 1