"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food appears at random positions on the game board and
    can be eaten by the snake to grow.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Food with a default segment size.
        
        Args:
            segment_size: The size of each game segment in pixels
        """
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self, boundaries: Tuple[int, int] = None) -> None:
        """
        Generate new food at a random position.
        
        Args:
            boundaries: A tuple (width, height) representing game boundaries.
                       If None, uses default boundaries of 800x600.
        """
        # Default boundaries if not provided
        if boundaries is None:
            boundaries = (800, 600)
            
        # Calculate maximum valid coordinates
        max_x = boundaries[0] - self.segment_size
        max_y = boundaries[1] - self.segment_size
        
        # Generate random position that aligns with grid
        self.position = (
            random.randint(0, max_x // self.segment_size) * self.segment_size,
            random.randint(0, max_y // self.segment_size) * self.segment_size
        )
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return pygame.Rect(self.position[0], self.position[1], 
                         self.segment_size, self.segment_size)