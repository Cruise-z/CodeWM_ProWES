"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the game's current state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on events."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including scores, round information,
        and any other relevant game data.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self, event: str = "default") -> None:
        """
        Update the game state based on the given event.
        
        This method processes different game events and updates the internal
        state accordingly. It can handle various types of events like scoring,
        round changes, or game over conditions.
        
        Args:
            event: A string representing the type of event that occurred.
                   Defaults to "default" for general updates.
        """
        # Handle different types of events
        if event == "score_point":
            self._game_data["score"] += 10
        elif event == "next_round":
            self._game_data["round"] += 1
        elif event == "game_over":
            self._game_data["game_over"] = True
        elif event == "player_wins":
            self._game_data["winner"] = "player"
        elif event == "enemy_wins":
            self._game_data["winner"] = "enemy"
        else:
            # Default behavior for unspecified events
            pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing all current game state data.
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        
        This method clears any accumulated game data and resets everything
        back to the default starting state.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }