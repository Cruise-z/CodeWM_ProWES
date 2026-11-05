"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, round information, etc."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._entities: Dict[str, Any] = {}

    def update(self) -> None:
        """
        Update the game state for the current frame/tick.
        
        This method would typically handle state transitions, score updates,
        round progression, and other game-wide state changes.
        """
        # Increment score when called (simplified for this example)
        self._score += 1
        
        # In a more complex game, this might:
        # - Check win/lose conditions
        # - Update round counters
        # - Manage player lives
        # - Handle power-up states
        # - Update UI elements
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number
        """
        return self._round_number

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True to mark game as over, False otherwise
        """
        self._game_over = game_over

    def add_entity(self, name: str, entity: Any) -> None:
        """
        Add an entity to the game state tracking.
        
        Args:
            name: Name identifier for the entity
            entity: The entity object to track
        """
        self._entities[name] = entity

    def get_entity(self, name: str) -> Any:
        """
        Get a tracked entity by name.
        
        Args:
            name: Name identifier for the entity
            
        Returns:
            The tracked entity or None if not found
        """
        return self._entities.get(name)

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all tracked entities and resets score and round.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._entities.clear()