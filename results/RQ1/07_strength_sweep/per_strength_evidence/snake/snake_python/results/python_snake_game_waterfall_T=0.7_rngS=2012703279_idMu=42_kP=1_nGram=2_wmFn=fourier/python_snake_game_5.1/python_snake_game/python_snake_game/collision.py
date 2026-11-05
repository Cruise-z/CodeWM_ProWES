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
    def check_snake_food_collision(snake_head: pygame.Rect, food_position: pygame.Rect) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The rectangle representing the snake's head position.
            food_position: The rectangle representing the food's position.
            
        Returns:
            True if the snake head collides with the food, False otherwise.
        """
        return snake_head.colliderect(food_position)
    
    @staticmethod
    def check_snake_boundary_collision(snake_head: pygame.Rect, 
                                      screen_width: int, 
                                      screen_height: int,
                                      segment_size: int = 20) -> bool:
        """
        Check if the snake's head has collided with the game boundary.
        
        Args:
            snake_head: The rectangle representing the snake's head position.
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
            
        Returns:
            True if the snake head collides with the boundary, False otherwise.
        """
        # Check if snake head goes beyond screen boundaries
        if (snake_head.left < 0 or snake_head.right > screen_width or
            snake_head.top < 0 or snake_head.bottom > screen_height):
            return True
        return False
    
    @staticmethod
    def check_snake_self_collision(snake_segments: list, 
                                  segment_size: int = 20) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of pygame.Rect objects representing snake segments.
            segment_size: The width and height of each snake segment.
            
        Returns:
            True if the snake head collides with any body segment, False otherwise.
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        
        # Check collision with all body segments except the head
        for segment in snake_segments[1:]:
            if head.colliderect(segment):
                return True
        return False