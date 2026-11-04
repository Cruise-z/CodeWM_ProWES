"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Food with its properties.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.position = (0, 0)
        self.is_eaten = False
        
    def generate_food(self, screen_width: int, screen_height: int, 
                     snake_segments: list) -> None:
        """
        Generate a new food item at a random position.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            # Generate random position within screen bounds
            x = random.randint(0, (screen_width // self.segment_size) - 1)
            y = random.randint(0, (screen_height // self.segment_size) - 1)
            
            # Convert to pixel coordinates
            new_position = (x * self.segment_size, y * self.segment_size)
            
            # Check if this position overlaps with any snake segment
            if new_position not in snake_segments:
                self.position = new_position
                self.is_eaten = False
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position
        
    def mark_eaten(self) -> None:
        """
        Mark the food as eaten.
        """
        self.is_eaten = True