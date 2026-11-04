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
        
        Sets up initial game state with default values.
        """
        self.game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """
        Update the game state based on events or conditions.
        
        Args:
            event: Optional event name that triggered the state update
            **kwargs: Additional data that might affect state updates
        """
        # Handle different types of events
        if event == "projectile_hit":
            # Increase score when projectile hits something
            self.game_data["score"] += 10
            # Decrease health if hit by enemy projectile
            if "damage" in kwargs:
                self.game_data["health"] -= kwargs["damage"]
                
        elif event == "new_round":
            # Start a new round
            self.game_data["round_number"] += 1
            self.game_data["health"] = 100  # Reset health
            
        elif event == "game_over":
            # End the game
            self.game_data["game_over"] = True
            if "winner" in kwargs:
                self.game_data["winner"] = kwargs["winner"]
                
        elif event == "player_action":
            # Handle player actions that affect state
            if "action_type" in kwargs:
                action = kwargs["action_type"]
                if action == "repair":
                    self.game_data["health"] = min(100, self.game_data["health"] + 20)
                elif action == "boost":
                    self.game_data["score"] += 50
                    
        # Check win/lose conditions
        if self.game_data["health"] <= 0:
            self.game_data["game_over"] = True
            self.game_data["winner"] = "Enemy"
            
        # Update any additional state information passed in kwargs
        for key, value in kwargs.items():
            if key not in ["event", "action_type"]:
                self.game_data[key] = value
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information
        """
        return self.game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.game_data = {
            "score": 0,
            "health": 100,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }