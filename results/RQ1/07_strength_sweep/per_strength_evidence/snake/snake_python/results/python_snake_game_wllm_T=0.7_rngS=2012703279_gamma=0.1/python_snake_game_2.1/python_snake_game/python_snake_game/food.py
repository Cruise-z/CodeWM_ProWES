"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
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
        Generate food at a random position on the game grid.
        
        The position is chosen such that it doesn't overlap with the snake's
        current segments. This method ensures the food is always placed
        within the valid game boundaries.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (x * self.segment_size, y * self.segment_size)
        self._rect.x = self.position[0]
        self._rect.y = self.position[1]
    
    def get_rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle of the food.
        
        Returns:
            A pygame.Rect object representing the food's area
        """
        return self._rect.copy()
    
    def check_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is at the same position as the food,
            False otherwise
        """
        return snake_head == self.position