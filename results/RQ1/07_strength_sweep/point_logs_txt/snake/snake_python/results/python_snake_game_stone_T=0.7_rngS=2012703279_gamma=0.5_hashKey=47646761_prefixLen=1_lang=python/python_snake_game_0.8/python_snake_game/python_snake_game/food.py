"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    Food items are generated at random positions and consumed by the snake
    to grow longer and increase score.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the food with a given segment size.
        
        Args:
            segment_size: The size of each game segment in pixels
        """
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten to trigger generation
        
    def generate_food(self, screen_width: int, screen_height: int, 
                     snake_segments: list) -> None:
        """
        Generate food at a random position that doesn't overlap with the snake.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-overlapping position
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
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        """
        self._is_eaten = True
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position