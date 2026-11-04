"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the game's current state based on events and actions.
"""

from typing import Literal, Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state with default scores, round information,
        and other game-related variables.
        """
        self.score: int = 0
        self.round: int = 1
        self.game_over: bool = False
        self.winner: str = ""
        self.last_event: str = ""

    def update(self, event: Literal["hit", "tick", "start", "end"]) -> None:
        """
        Update the game state based on a given event.
        
        Args:
            event (Literal["hit", "tick", "start", "end"]): The event that occurred
                in the game which triggers a state update.
        """
        self.last_event = event
        
        if event == "hit":
            # Increase score when a hit occurs
            self.score += 10
            
        elif event == "tick":
            # Perform any tick-based updates here if needed
            # For now, we'll just track that a tick happened
            pass
            
        elif event == "start":
            # Reset game state at the beginning of a new game
            self.score = 0
            self.round = 1
            self.game_over = False
            self.winner = ""
            
        elif event == "end":
            # Mark the game as over
            self.game_over = True
            # Determine winner based on score or other criteria if needed
            # For now, we'll just set a generic winner
            self.winner = "Player" if self.score > 0 else "None"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state values.
        """
        return {
            "score": self.score,
            "round": self.round,
            "game_over": self.game_over,
            "winner": self.winner,
            "last_event": self.last_event
        }