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
        # Increment score when a projectile hits a tank
        # In a more complex implementation, this might be triggered
        # by collision events or other game mechanics
        self._score += 10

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

    def increment_round(self) -> None:
        """
        Increment the round number.
        
        This would typically be called when a round completes.
        """
        self._round_number += 1

    def add_entity(self, entity_id: str, entity_data: Any) -> None:
        """
        Add an entity to the game state tracking.
        
        Args:
            entity_id: Unique identifier for the entity
            entity_data: Data or reference to the entity
        """
        self._entities[entity_id] = entity_data

    def get_entity(self, entity_id: str) -> Any:
        """
        Get an entity from the game state tracking.
        
        Args:
            entity_id: Unique identifier for the entity
            
        Returns:
            The entity data or None if not found
        """
        return self._entities.get(entity_id)

    def remove_entity(self, entity_id: str) -> None:
        """
        Remove an entity from the game state tracking.
        
        Args:
            entity_id: Unique identifier for the entity
        """
        if entity_id in self._entities:
            del self._entities[entity_id]