"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-boundary, and snake-self collisions.
    """
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int],
                           segment_size: int = 20) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            food_position: The position of the food (x, y)
            segment_size: The width and height of each snake segment
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        # Check if the distance between head and food is less than segment size
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Simple bounding box collision detection
        return (abs(head_x - food_x) < segment_size and 
                abs(head_y - food_y) < segment_size)
    
    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int],
                               screen_width: int = 800,
                               screen_height: int = 600,
                               segment_size: int = 20) -> bool:
        """
        Check if the snake head has collided with the game boundary.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
            
        Returns:
            True if the snake head collides with the boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
    
    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]],
                            segment_size: int = 20) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segments (x, y positions)
            segment_size: The width and height of each snake segment
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        # Get the head position
        head = snake_segments[0]
        
        # Check if head collides with any other segment (excluding tail)
        for segment in snake_segments[1:]:
            # Simple bounding box collision detection
            if (abs(head[0] - segment[0]) < segment_size and 
                abs(head[1] - segment[1]) < segment_size):
                return True
        return False