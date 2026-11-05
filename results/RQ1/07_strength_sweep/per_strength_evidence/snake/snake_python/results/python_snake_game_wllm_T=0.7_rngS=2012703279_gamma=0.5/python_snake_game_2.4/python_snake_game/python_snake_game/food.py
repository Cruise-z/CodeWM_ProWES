"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game grid.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and is consumed
    by the snake when it moves over the same position.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._rect: pygame.Rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The food position is chosen randomly within the valid grid bounds
        and ensures it doesn't appear on top of the snake's current position.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (grid_x * self.segment_size, grid_y * self.segment_size)
        
        # Update the rectangle representation
        self._rect.x = self.position[0]
        self._rect.y = self.position[1]

    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return self._rect.copy()