"""
Collision detection module for the Snake Game.

This module implements the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

import pygame
from typing import Tuple


class Collision:
    """
    Handles collision detection logic for the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_collision_with_food(snake_head: Tuple[int, int], 
                                 food_position: Tuple[int, int], 
                                 segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The x, y coordinates of the snake's head.
            food_position: The x, y coordinates of the food item.
            segment_size: The width and height of each snake segment.
            
        Returns:
            True if the snake head and food are in the same position, False otherwise.
        """
        return snake_head == food_position
    
    @staticmethod
    def check_collision_with_walls(snake_head: Tuple[int, int], 
                                   screen_width: int, 
                                   screen_height: int, 
                                   segment_size: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The x, y coordinates of the snake's head.
            screen_width: The width of the game screen in pixels.
            screen_height: The height of the game screen in pixels.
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
    def check_collision_with_self(snake_segments: list, 
                                  segment_size: int) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing each segment's x, y coordinates.
            segment_size: The width and height of each snake segment.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        body_segments = snake_segments[1:]  # Exclude head from body check
        
        return head in body_segments