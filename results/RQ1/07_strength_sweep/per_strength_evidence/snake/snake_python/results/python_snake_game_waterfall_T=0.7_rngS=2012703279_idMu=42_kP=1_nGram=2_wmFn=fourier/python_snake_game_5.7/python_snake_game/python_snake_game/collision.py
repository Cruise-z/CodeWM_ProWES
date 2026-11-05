"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

import pygame
from typing import Tuple


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-boundary, and snake-self collisions.
    """

    @staticmethod
    def check_snake_food_collision(snake_head: Tuple[int, int], 
                                   food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head.
            food_position: The (x, y) coordinates of the food item.
            
        Returns:
            True if the snake head and food position match, False otherwise.
        """
        return snake_head == food_position

    @staticmethod
    def check_snake_boundary_collision(snake_head: Tuple[int, int], 
                                       screen_width: int, 
                                       screen_height: int,
                                       segment_size: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head.
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise.
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False

    @staticmethod
    def check_snake_self_collision(snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of (x, y) coordinates for each snake segment.
            
        Returns:
            True if the snake head has collided with any part of its body,
            False otherwise.
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False