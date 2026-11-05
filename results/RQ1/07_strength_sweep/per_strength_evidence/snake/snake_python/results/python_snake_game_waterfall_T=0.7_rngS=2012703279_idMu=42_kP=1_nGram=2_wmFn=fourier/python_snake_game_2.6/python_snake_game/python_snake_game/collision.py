"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles the detection
of collisions between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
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
            True if the head has hit a wall, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
    
    def check_snake_collision(self, head_position: Tuple[int, int], 
                             body_positions: list) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            body_positions: List of (x, y) coordinates for body segments
            
        Returns:
            True if the head has hit any body segment, False otherwise
        """
        return head_position in body_positions
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the head has reached the food position, False otherwise
        """
        return head_position == food_position