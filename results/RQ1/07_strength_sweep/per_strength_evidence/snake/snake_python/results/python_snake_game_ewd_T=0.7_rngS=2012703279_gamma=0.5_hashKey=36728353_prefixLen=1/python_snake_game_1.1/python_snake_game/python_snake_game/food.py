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
    Represents the food in the Snake Game.
    
    The food is randomly positioned within the game screen and
    can be eaten by the snake to grow.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Food with a default segment size.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it gets generated on first call
        
    def generate_food(self, screen_width: int, screen_height: int, 
                     snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within screen bounds
            x = random.randint(0, (screen_width // self.segment_size) - 1)
            y = random.randint(0, (screen_height // self.segment_size) - 1)
            
            # Convert to pixel coordinates
            self.position = (x * self.segment_size, y * self.segment_size)
            
            # Check if this position overlaps with any snake segment
            if self.position not in snake_segments:
                break
                
        self._is_eaten = False
        
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
        
    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        """
        self._is_eaten = True