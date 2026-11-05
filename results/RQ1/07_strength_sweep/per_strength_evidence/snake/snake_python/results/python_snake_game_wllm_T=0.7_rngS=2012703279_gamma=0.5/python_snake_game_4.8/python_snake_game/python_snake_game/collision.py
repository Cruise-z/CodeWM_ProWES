"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """Handles collision detection for the game entities."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the collision detector with screen dimensions.

        Args:
            screen_size: The dimensions of the game screen (width, height)
        """
        self._screen_size = screen_size

    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_body: list,
                       boundary_check: bool = True) -> str:
        """
        Check for collisions in the game.

        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            snake_body: List of snake body segment positions
            boundary_check: Whether to check boundary collisions

        Returns:
            String indicating the type of collision:
            - "none" if no collision
            - "food" if snake ate food
            - "boundary" if snake hit boundary
            - "self" if snake collided with itself
        """
        # Check if snake ate food
        if snake_head == food_position:
            return "food"
            
        # Check boundary collision
        if boundary_check:
            screen_width, screen_height = self._screen_size
            head_x, head_y = snake_head
            
            if (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height):
                return "boundary"
        
        # Check self collision (excluding the tail since it moves)
        if snake_head in snake_body[1:]:
            return "self"
            
        return "none"

    def check_snake_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundary.

        Args:
            snake_head: Position of the snake's head (x, y)

        Returns:
            True if collision with boundary, False otherwise
        """
        screen_width, screen_height = self._screen_size
        head_x, head_y = snake_head
        
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)

    def check_snake_self_collision(self, snake_head: Tuple[int, int], 
                                  snake_body: list) -> bool:
        """
        Check if the snake's head has collided with its own body.

        Args:
            snake_head: Position of the snake's head (x, y)
            snake_body: List of snake body segment positions

        Returns:
            True if collision with self, False otherwise
        """
        return snake_head in snake_body[1:]

    def reset(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Reset the collision detector with new screen dimensions.

        Args:
            screen_size: The dimensions of the game screen (width, height)
        """
        self._screen_size = screen_size