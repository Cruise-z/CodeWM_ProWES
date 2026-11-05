"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles various collision
checks between game entities.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection between game entities."""
    
    @staticmethod
    def check_collision_between_rects(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
        """
        Check if two rectangles collide with each other.
        
        Args:
            rect1: First rectangle to check
            rect2: Second rectangle to check
            
        Returns:
            True if the rectangles intersect, False otherwise
        """
        return rect1.colliderect(rect2)
        
    @staticmethod
    def check_food_collision(snake_segments: List[Tuple[int, int]], 
                           food_position: Tuple[int, int], 
                           segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_segments: List of all snake segment positions
            food_position: Current food position
            segment_size: Size of each grid segment
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_segments:
            return False
            
        head_position = snake_segments[0]
        head_rect = pygame.Rect(head_position[0], head_position[1], segment_size, segment_size)
        food_rect = pygame.Rect(food_position[0], food_position[1], segment_size, segment_size)
        
        return Collision.check_collision_between_rects(head_rect, food_rect)
        
    @staticmethod
    def check_wall_collision(snake_head: Tuple[int, int], 
                           window_width: int, 
                           window_height: int, 
                           segment_size: int) -> bool:
        """
        Check if the snake has hit the game boundaries.
        
        Args:
            snake_head: Position of the snake's head
            window_width: Width of the game window
            window_height: Height of the game window
            segment_size: Size of each grid segment
            
        Returns:
            True if snake head hits the wall, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside window boundaries
        if (head_x < 0 or head_x >= window_width or 
            head_y < 0 or head_y >= window_height):
            return True
            
        return False