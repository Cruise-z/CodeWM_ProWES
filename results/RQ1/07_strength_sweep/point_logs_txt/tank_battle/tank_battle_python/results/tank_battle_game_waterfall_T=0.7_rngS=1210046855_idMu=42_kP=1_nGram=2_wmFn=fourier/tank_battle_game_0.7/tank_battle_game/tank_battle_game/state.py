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
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method would typically process events like collisions,
        player actions, and game progress to update the overall game state.
        """
        # In a more complete implementation, this would:
        # - Process collision events
        # - Update scores
        # - Handle life loss
        # - Check win/lose conditions
        # - Update level progression
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state values.
        """
        return self._game_state.copy()

    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to the provided values.
        
        Args:
            state: A dictionary containing game state values to set.
        """
        self._game_state.update(state)

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_state["score"] += points

    def decrement_lives(self) -> None:
        """
        Decrement the number of lives remaining.
        
        This method reduces the player's lives by one and checks
        if the game should end due to lack of lives.
        """
        self._game_state["lives"] -= 1
        if self._game_state["lives"] <= 0:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "enemy"

    def next_level(self) -> None:
        """
        Advance to the next game level.
        
        Increases the level counter and resets relevant game state elements.
        """
        self._game_state["level"] += 1
        # Reset any level-specific state here if needed