"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
            segment_size: The size of each snake segment in pixels.
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head.
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position.
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's position.
        The head moves according to the current direction, and other segments follow.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Update segments
        self._segments = [new_head] + self._segments[:-1]

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will grow by one segment the next time it moves.
        """
        self._growth_pending += 1

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction.
                          Valid values are (-1, 0), (1, 0), (0, -1), (0, 1).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def check_collision(self, position: Tuple[int, int], 
                       exclude_tail: bool = False) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: The position to check for collision.
            exclude_tail: If True, exclude the tail segment from collision check.
            
        Returns:
            True if the position collides with the snake, False otherwise.
        """
        segments_to_check = self._segments[1:] if exclude_tail else self._segments
        
        for segment in segments_to_check:
            if segment == position:
                return True
        return False

    def update(self) -> None:
        """
        Update the snake state.
        
        Handles pending growth and performs movement.
        """
        if self._growth_pending > 0:
            # Add a new segment at the tail
            tail = self._segments[-1]
            self._segments.append(tail)
            self._growth_pending -= 1
            
        self.move()