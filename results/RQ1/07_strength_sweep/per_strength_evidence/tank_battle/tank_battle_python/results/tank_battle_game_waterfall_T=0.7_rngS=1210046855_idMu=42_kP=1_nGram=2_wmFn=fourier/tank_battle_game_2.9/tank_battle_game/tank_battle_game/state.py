"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the game's current state based on events and actions.
"""

from typing import Optional, Union


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state with score, health, and other relevant attributes.
        """
        self.score: int = 0
        self.health: int = 100
        self.game_over: bool = False
        self.winner: Optional[str] = None

    def update(self, event: str) -> None:
        """
        Update the game state based on a given event.
        
        Args:
            event (str): The event that occurred in the game.
                         Possible values: "hit", "tick", "win", "lose".
        """
        if event == "hit":
            # Decrease health when hit
            self.health -= 10
            if self.health <= 0:
                self.health = 0
                self.game_over = True
                self.winner = "enemy"
                
        elif event == "tick":
            # Increment score for each tick
            self.score += 1
            
        elif event == "win":
            # Set game as won
            self.game_over = True
            self.winner = "player"
            
        elif event == "lose":
            # Set game as lost
            self.game_over = True
            self.winner = "enemy"