"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self._segments.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the snake's position by adding a new head segment
        and removing the tail segment unless growth is pending.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._segments.pop()
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will not lose its tail segment on the next move.
        """
        self._growth_pending += 1
    
    def check_collision(self, position: Tuple[int, int], 
                       exclude_tail: bool = True) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: The position to check for collision
            exclude_tail: Whether to exclude the tail from collision check
            
        Returns:
            True if there is a collision, False otherwise
        """
        segments_to_check = self._segments[1:] if exclude_tail else self._segments
        
        return position in segments_to_check
    
    def is_self_colliding(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any other segment, False otherwise
        """
        return self.check_collision(self.head, exclude_tail=True)
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments = [initial_position]
        self._direction = (1, 0)
        self._growth_pending = 0