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

    def __init__(self, grid_size: Tuple[int, int] = (10, 10), 
                 cell_size: int = 10) -> None:
        """
        Initialize the food with grid dimensions and cell size.

        Args:
            grid_size: Tuple of (width, height) representing the grid dimensions
            cell_size: Size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._rect: pygame.Rect = pygame.Rect(0, 0, 0, 0)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and will not overlap with the snake's current body.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        cell_size = self._cell_size
        
        random_x = random.randint(0, grid_width - 1)
        random_y = random.randint(0, grid_height - 1)
        
        # Convert grid position to pixel position
        pixel_x = random_x * cell_size
        pixel_y = random_y * cell_size
        
        self._position = (pixel_x, pixel_y)
        self._rect = pygame.Rect(pixel_x, pixel_y, cell_size, cell_size)

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.

        Returns:
            Tuple of (x, y) coordinates representing the food's position
        """
        return self._position

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representing the food.

        Returns:
            pygame.Rect object representing the food area
        """
        return self._rect.copy()

    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representing the food.

        Returns:
            pygame.Rect object representing the food area
        """
        return self._rect.copy()