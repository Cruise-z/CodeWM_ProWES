"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between game entities.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to check various types of collisions
    that occur during gameplay, such as snake-self collisions and
    snake-food collisions.
    """

    @staticmethod
    def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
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
    def check_snake_wall_collision(snake_rect: pygame.Rect, 
                                   screen_width: int, 
                                   screen_height: int) -> bool:
        """
        Check if the snake has collided with the screen boundaries.
        
        Args:
            snake_rect: Rectangle representing the snake's bounds
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            
        Returns:
            True if the snake collides with screen boundaries, False otherwise
        """
        # Create screen boundary rectangles
        left_boundary = pygame.Rect(0, 0, 1, screen_height)
        right_boundary = pygame.Rect(screen_width - 1, 0, 1, screen_height)
        top_boundary = pygame.Rect(0, 0, screen_width, 1)
        bottom_boundary = pygame.Rect(0, screen_height - 1, screen_width, 1)
        
        # Check collision with any boundary
        return (Collision.check_collision(snake_rect, left_boundary) or
                Collision.check_collision(snake_rect, right_boundary) or
                Collision.check_collision(snake_rect, top_boundary) or
                Collision.check_collision(snake_rect, bottom_boundary))

    @staticmethod
    def check_snake_food_collision(snake_rect: pygame.Rect, 
                                   food_rect: pygame.Rect) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake_rect: Rectangle representing the snake's bounds
            food_rect: Rectangle representing the food's bounds
            
        Returns:
            True if the snake collides with the food, False otherwise
        """
        return Collision.check_collision(snake_rect, food_rect)