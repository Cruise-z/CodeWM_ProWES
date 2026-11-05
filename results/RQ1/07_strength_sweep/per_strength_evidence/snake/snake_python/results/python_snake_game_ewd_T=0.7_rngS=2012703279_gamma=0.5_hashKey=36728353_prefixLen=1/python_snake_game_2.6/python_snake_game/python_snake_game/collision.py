"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
scenarios in the snake game including snake-wall collisions and snake-self collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay such as wall collisions, self collisions,
    and food consumption collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize collision detector with game boundaries.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each grid segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: Tuple (x, y) representing the position to check
            
        Returns:
            True if the position is outside the game boundaries, False otherwise
        """
        x, y = position
        
        # Check if position is outside the screen boundaries
        return (x < 0 or x >= self._screen_width or 
                y < 0 or y >= self._screen_height)
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any part of its body.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            
        Returns:
            True if head collides with body, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding the head itself)
        return head in snake_segments[1:]
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position
            food_position: Tuple (x, y) representing the food's position
            
        Returns:
            True if head collides with food, False otherwise
        """
        return snake_head == food_position
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int],
                       screen_width: int,
                       screen_height: int) -> bool:
        """
        Comprehensive collision check for the game.
        
        This method checks all possible collision scenarios:
        - Wall collisions
        - Self collisions
        - Food collisions (this would typically be handled separately)
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position
            snake_segments: List of tuples representing snake segment positions
            food_position: Tuple (x, y) representing the food's position
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Create a temporary collision detector with current parameters
        temp_collision = Collision(screen_width, screen_height, self._segment_size)
        
        # Check for wall collision
        if temp_collision.check_wall_collision(snake_head):
            return True
            
        # Check for self collision
        if temp_collision.check_self_collision(snake_segments):
            return True
            
        # Note: Food collision is typically handled separately as it triggers growth
        # rather than ending the game
        
        return False