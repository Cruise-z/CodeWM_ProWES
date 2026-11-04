"""
Collision detection module for the Snake Game.

This module implements the Collision class which handles various collision
detection scenarios including snake-food collisions and snake-self collisions.
"""

import pygame
from typing import Tuple


class Collision:
    """
    Handles collision detection logic for the Snake Game.
    
    This class provides methods to check if the snake has collided with
    food, itself, or the boundaries of the game area.
    """
    
    @staticmethod
    def check_collision_with_food(snake_head: Tuple[int, int], 
                                 food_position: Tuple[int, int], 
                                 segment_size: int = 20) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The x, y coordinates of the snake's head
            food_position: The x, y coordinates of the food
            segment_size: The width and height of each grid cell
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake_head == food_position
    
    @staticmethod
    def check_collision_with_self(snake_segments: list, 
                                  segment_size: int = 20) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            segment_size: The width and height of each grid cell
            
        Returns:
            True if collision detected, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        body = snake_segments[1:]
        
        return head in body
    
    @staticmethod
    def check_collision_with_walls(snake_head: Tuple[int, int], 
                                   screen_width: int, 
                                   screen_height: int, 
                                   segment_size: int = 20) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The x, y coordinates of the snake's head
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each grid cell
            
        Returns:
            True if collision with walls detected, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False