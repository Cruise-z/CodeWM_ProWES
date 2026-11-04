"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    Food items are randomly generated within the game boundaries
    and can be eaten by the snake to grow.
    """
    
    def __init__(self, segment_size: int = 20, 
                 screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game dimensions.
        
        Args:
            segment_size: The width and height of each snake segment
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.is_eaten: bool = True  # Initially marked as eaten to trigger generation
        
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food position is constrained to be within the game boundaries
        and aligned to the grid defined by segment_size.
        """
        # Calculate maximum valid coordinates
        max_x = (self.screen_width // self.segment_size) - 1
        max_y = (self.screen_height // self.segment_size) - 1
        
        # Generate random position within bounds
        rand_x = random.randint(0, max_x)
        rand_y = random.randint(0, max_y)
        
        # Set position aligned to grid
        self.position = (rand_x * self.segment_size, rand_y * self.segment_size)
        self.is_eaten = False
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self.position
        
    def is_consumed(self) -> bool:
        """
        Check if the food has been consumed.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self.is_eaten
        
    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This will cause the food to be regenerated on the next update cycle.
        """
        self.is_eaten = True