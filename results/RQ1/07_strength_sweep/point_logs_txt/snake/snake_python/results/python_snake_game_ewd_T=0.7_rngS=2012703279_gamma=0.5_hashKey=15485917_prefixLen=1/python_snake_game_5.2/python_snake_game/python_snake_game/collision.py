"""
Collision detection module for the Snake game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including snake-self collisions,
    food consumption, and boundary collisions.
    """

    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size

    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> str:
        """
        Check for all possible collisions and determine the game state.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: All current snake segment positions
            food_position: The current position of the food
            
        Returns:
            A string indicating the type of collision or 'none':
            - 'self': Snake collided with itself
            - 'food': Snake ate food
            - 'boundary': Snake hit the boundary
            - 'none': No collision occurred
        """
        # Check for collision with self
        if self._check_self_collision(snake_head, snake_segments):
            return 'self'
            
        # Check for food collision
        if self._check_food_collision(snake_head, food_position):
            return 'food'
            
        # Check for boundary collision
        if self._check_boundary_collision(snake_head):
            return 'boundary'
            
        return 'none'

    def _check_self_collision(self, snake_head: Tuple[int, int], 
                             snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with any part of its body.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: All current snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip the head segment when checking for self-collision
        for segment in snake_segments[1:]:
            if snake_head == segment:
                return True
        return False

    def _check_food_collision(self, snake_head: Tuple[int, int], 
                            food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake_head == food_position

    def _check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundary.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self._screen_width or 
            head_y < 0 or head_y >= self._screen_height):
            return True
            
        return False