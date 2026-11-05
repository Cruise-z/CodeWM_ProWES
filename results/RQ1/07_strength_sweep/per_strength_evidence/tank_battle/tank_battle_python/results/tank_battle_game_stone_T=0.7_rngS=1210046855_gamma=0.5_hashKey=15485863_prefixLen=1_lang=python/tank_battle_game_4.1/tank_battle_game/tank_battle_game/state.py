"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the overall game state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state dictionary with common game elements.
        """
        self._game_state = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Dict[str, Any] = None) -> None:
        """
        Update the game state based on the provided event.
        
        Args:
            event: Dictionary containing event data that might affect game state
        """
        # Handle different types of events
        if event is None:
            event = {}
        
        # Example state updates based on events
        if "damage" in event:
            self._game_state["health"] -= event["damage"]
            if self._game_state["health"] <= 0:
                self._game_state["health"] = 0
                self._game_state["game_over"] = True
                self._game_state["winner"] = "enemy"
        
        if "score_increase" in event:
            self._game_state["score"] += event["score_increase"]
        
        if "level_up" in event:
            self._game_state["level"] += 1
        
        # Ensure health doesn't go below zero
        if self._game_state["health"] < 0:
            self._game_state["health"] = 0
        
        # Ensure score doesn't go below zero
        if self._game_state["score"] < 0:
            self._game_state["score"] = 0