"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
checks between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake
    and various game elements like food, walls, and itself.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or
                head_y < 0 or head_y >= self.screen_height)
    
    def check_food_collision(self, snake_head: Tuple[int, int],
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position
    
    def check_self_collision(self, snake_head: Tuple[int, int],
                           body_positions: list) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            body_positions: List of (x, y) coordinates for each body segment
            
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        return snake_head in body_positions