"""
Snake entity module for the Snake game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to player input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction = (1, 0)  # Start moving right
        self._next_direction = (1, 0)
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the direction.
        The head moves according to the direction, and each subsequent
        segment follows the previous one.
        """
        # Update direction
        self._direction = self._next_direction
        
        # Get current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless snake is growing)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position,
        effectively increasing the snake's length.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents the snake from reversing into itself.
        
        Args:
            new_direction: The new direction as (dx, dy) where
                          dx and dy are -1, 0, or 1
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._segments[0]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all the segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        A collision occurs when the snake's head occupies the same 
        position as any of its body segments.
        
        Returns:
            True if collision occurred, False otherwise
        """
        head = self._segments[0]
        # Check if head collides with any body segment (skip the head itself)
        for segment in self._segments[1:]:
            if head == segment:
                return True
        return False
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The new starting position of the snake's head
        """
        self._segments = [initial_position]
        self._direction = (1, 0)
        self._next_direction = (1, 0)