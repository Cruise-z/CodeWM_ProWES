"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items that the snake can eat.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is a single item that appears randomly on the game board
    and can be eaten by the snake to grow longer.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new position for the food item.
        
        The food position is chosen randomly within the bounds of the screen,
        ensuring it aligns with the grid defined by segment_size.
        """
        # Calculate maximum valid positions considering screen boundaries and segment size
        max_x = (self.screen_width // self.segment_size) - 1
        max_y = (self.screen_height // self.segment_size) - 1
        
        # Generate random coordinates within valid range
        rand_x = random.randint(0, max_x)
        rand_y = random.randint(0, max_y)
        
        # Set position based on grid coordinates
        self.position = (rand_x * self.segment_size, rand_y * self.segment_size)
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return pygame.Rect(self.position[0], self.position[1], self.segment_size, self.segment_size)