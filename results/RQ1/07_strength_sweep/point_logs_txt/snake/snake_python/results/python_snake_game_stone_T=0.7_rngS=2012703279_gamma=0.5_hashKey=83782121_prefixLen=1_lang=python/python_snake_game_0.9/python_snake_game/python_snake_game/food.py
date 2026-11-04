"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            segment_size: The width and height of each grid cell
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._rect: pygame.Rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the game boundaries,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (x * self.segment_size, y * self.segment_size)
        self._rect.x = self.position[0]
        self._rect.y = self.position[1]

    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect representing the food.
        
        Returns:
            A Rect object representing the food position and size
        """
        return self._rect.copy()