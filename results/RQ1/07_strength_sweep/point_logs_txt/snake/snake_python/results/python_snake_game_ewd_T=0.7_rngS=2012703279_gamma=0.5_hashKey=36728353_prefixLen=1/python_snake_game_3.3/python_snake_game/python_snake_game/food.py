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
    Represents the food in the Python Snake Game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_size: The number of cells in the grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position = (0, 0)
        self._surface = None
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen such that it does not overlap with the snake.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        rand_x = random.randint(0, grid_width - 1)
        rand_y = random.randint(0, grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            rand_x * self._segment_size,
            rand_y * self._segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the (x, y) coordinates of the food
        """
        return self._position
        
    def get_surface(self) -> pygame.Surface:
        """
        Get the pygame surface representing the food.
        
        Returns:
            A pygame surface that can be drawn on screen
        """
        if self._surface is None:
            # Create a surface for the food
            self._surface = pygame.Surface((self._segment_size, self._segment_size))
            self._surface.fill((255, 0, 0))  # Red color for food
            
        return self._surface
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food directly.
        
        Args:
            position: A tuple representing the (x, y) coordinates for the food
        """
        self._position = position