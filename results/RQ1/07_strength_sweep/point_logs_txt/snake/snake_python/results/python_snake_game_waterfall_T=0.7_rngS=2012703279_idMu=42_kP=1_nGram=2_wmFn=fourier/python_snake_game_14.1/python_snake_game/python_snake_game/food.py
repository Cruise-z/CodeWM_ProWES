"""
Food generation module for the Snake Game.

This module implements the Food class which handles the generation and
positioning of food items for the snake to consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly positioned on the game board and can be eaten by the snake
    to grow longer and increase the score.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with game dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment (and food)
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new position for the food item.
        
        The food position is randomly selected within the game bounds,
        ensuring it aligns with the grid system defined by segment_size.
        """
        # Calculate maximum valid x and y positions
        max_x = self.screen_width - self.segment_size
        max_y = self.screen_height - self.segment_size
        
        # Generate random positions that are multiples of segment_size
        random_x = random.randint(0, max_x // self.segment_size) * self.segment_size
        random_y = random.randint(0, max_y // self.segment_size) * self.segment_size
        
        self.position = (random_x, random_y)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The x, y coordinates of the food item
        """
        return self.position