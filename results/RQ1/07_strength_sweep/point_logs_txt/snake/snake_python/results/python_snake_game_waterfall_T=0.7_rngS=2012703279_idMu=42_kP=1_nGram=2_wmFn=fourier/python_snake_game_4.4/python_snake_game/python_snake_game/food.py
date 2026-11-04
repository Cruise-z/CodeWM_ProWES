"""
Food entity implementation for the Snake Game.

This module defines the Food class which handles the generation and positioning
of food items that the snake can consume to grow.
"""

import pygame
import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly positioned on the game board and can be eaten by the snake
    to increase its length and score.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20, min_distance_from_edge: int = 40):
        """
        Initialize a new Food instance.
        
        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
            min_distance_from_edge: Minimum distance from screen edges where food can appear.
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.min_distance_from_edge = min_distance_from_edge
        self.position = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food position randomly on the screen.
        
        The food will be positioned within the bounds of the screen, ensuring it
        doesn't appear too close to the edges.
        """
        # Calculate valid range for food position
        min_x = self.min_distance_from_edge
        max_x = self.screen_width - self.min_distance_from_edge - self.segment_size
        min_y = self.min_distance_from_edge
        max_y = self.screen_height - self.min_distance_from_edge - self.segment_size
        
        # Ensure valid range
        if max_x < min_x:
            max_x = min_x
        if max_y < min_y:
            max_y = min_y
            
        # Generate random position within valid range
        x = random.randint(min_x // self.segment_size, max_x // self.segment_size) * self.segment_size
        y = random.randint(min_y // self.segment_size, max_y // self.segment_size) * self.segment_size
        
        self.position.x = x
        self.position.y = y
    
    def get_position(self) -> pygame.Rect:
        """
        Get the rectangle representing the food's position.
        
        Returns:
            A pygame.Rect object representing the food's position.
        """
        return self.position