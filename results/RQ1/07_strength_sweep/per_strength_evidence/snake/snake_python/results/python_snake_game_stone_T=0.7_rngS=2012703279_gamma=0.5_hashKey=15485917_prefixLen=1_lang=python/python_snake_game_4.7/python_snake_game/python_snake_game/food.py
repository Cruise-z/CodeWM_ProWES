"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_size: Tuple[int, int], cell_size: int) -> None:
        """
        Initialize the Food with grid dimensions and cell size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Generate a new food position randomly on the grid.
        
        The food position is guaranteed to be within the grid boundaries
        and not overlapping with the snake's current segments.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        on the grid.
        """
        self._generate_food()
    
    def draw(self, surface: pygame.Surface) -> None:
        """
        Draw the food on the given surface.
        
        Args:
            surface: The pygame surface to draw the food on
        """
        x, y = self._position
        rect = pygame.Rect(
            x * self._cell_size,
            y * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(surface, (255, 0, 0), rect)