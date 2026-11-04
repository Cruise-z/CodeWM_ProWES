"""
Food entity implementation for the Snake game.

This module contains the Food class which handles food generation
and position management within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, boundary_width: int, boundary_height: int):
        """
        Initialize the Food with game boundary dimensions.
        
        Args:
            boundary_width: Width of the game boundary.
            boundary_height: Height of the game boundary.
        """
        self._boundary_width = boundary_width
        self._boundary_height = boundary_height
        self._position = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location within the boundary.
        """
        self._position = (
            random.randint(0, self._boundary_width - 1),
            random.randint(0, self._boundary_height - 1)
        )
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self._position
        
    def regenerate_food(self, snake_segments: list) -> None:
        """
        Regenerate food at a new position that doesn't overlap with snake segments.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments.
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break