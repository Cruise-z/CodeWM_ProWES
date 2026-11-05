"""
Food entity module for the Snake Game.

This module implements the Food class which handles the generation and
management of food items that the snake can consume to grow.
"""

import pygame
import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food appears at random locations on the game board and can be eaten
    by the snake to increase its size and score.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20):
        """
        Initialize the Food with game board dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels.
            screen_height: The height of the game screen in pixels.
            segment_size: The width and height of each snake segment (used for alignment).
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random location on the game board.
        
        The food position is aligned to the grid defined by segment_size
        to ensure it lines up properly with snake segments.
        """
        # Calculate maximum positions considering the segment size
        max_x = self.screen_width - self.segment_size
        max_y = self.screen_height - self.segment_size
        
        # Generate random positions and align them to the grid
        random_x = random.randint(0, max_x // self.segment_size) * self.segment_size
        random_y = random.randint(0, max_y // self.segment_size) * self.segment_size
        
        self.position = (random_x, random_y)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The x, y coordinates of the food item.
        """
        return self.position
    
    def draw(self, screen: pygame.Surface, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Draw the food item on the given screen surface.
        
        Args:
            screen: The pygame surface to draw the food on.
            color: RGB color tuple for drawing the food item.
        """
        pygame.draw.rect(
            screen,
            color,
            pygame.Rect(self.position[0], self.position[1], 
                       self.segment_size, self.segment_size)
        )