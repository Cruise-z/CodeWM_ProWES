"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game that the snake can eat."""

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a grid size.

        Args:
            grid_size: Tuple of (width, height) representing the grid dimensions
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.

        Returns:
            Tuple of (x, y) coordinates representing the food position
        """
        return self._position

    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location on the grid.
        
        The position is chosen such that it does not collide with the snake's body.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        self._position = (
            random.randint(0, grid_width - 1),
            random.randint(0, grid_height - 1)
        )

    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position that doesn't overlap with snake body.

        Args:
            snake_body: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break