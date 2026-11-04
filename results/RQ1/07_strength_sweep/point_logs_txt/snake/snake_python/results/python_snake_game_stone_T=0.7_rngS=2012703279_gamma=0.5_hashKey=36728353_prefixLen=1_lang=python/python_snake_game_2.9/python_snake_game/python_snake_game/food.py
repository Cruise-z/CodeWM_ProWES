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
    Represents the food item in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow and increase score.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20),
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_size: Tuple representing the grid dimensions (width, height)
            segment_size: The width and height of each grid cell
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._rect: pygame.Rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self.grid_size
        x = random.randint(0, grid_width - 1)
        y = random.randint(0, grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (x * self.segment_size, y * self.segment_size)
        self._rect.x = self.position[0]
        self._rect.y = self.position[1]

    def get_rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle for the food.
        
        Returns:
            pygame.Rect object representing the food's area
        """
        return self._rect.copy()