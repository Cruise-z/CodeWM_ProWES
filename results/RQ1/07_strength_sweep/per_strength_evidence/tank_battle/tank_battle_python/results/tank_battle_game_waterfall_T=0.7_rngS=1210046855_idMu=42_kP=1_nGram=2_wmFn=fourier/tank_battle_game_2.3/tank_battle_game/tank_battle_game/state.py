"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, round information, etc."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up default game state parameters such as score, round number,
        and game status flags.
        """
        self.score: int = 0
        self.round: int = 1
        self.game_over: bool = False
        self.winner: str = ""
        self.settings: Dict[str, Any] = {
            "max_rounds": 10,
            "initial_lives": 3
        }

    def update(self) -> None:
        """
        Update the game state based on current game events.
        
        This method should be called after each game cycle to update
        relevant state variables such as score, round counter, etc.
        """
        # Example state update logic
        # In a more complex implementation, this might check for win conditions,
        # update scores based on hits, etc.
        pass

    def get_state_info(self) -> Dict[str, Any]:
        """
        Get current game state information.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information
        """
        return {
            "score": self.score,
            "round": self.round,
            "game_over": self.game_over,
            "winner": self.winner,
            "settings": self.settings
        }

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all state information and resets to default starting values.
        """
        self.score = 0
        self.round = 1
        self.game_over = False
        self.winner = ""
        self.settings = {
            "max_rounds": 10,
            "initial_lives": 3
        }