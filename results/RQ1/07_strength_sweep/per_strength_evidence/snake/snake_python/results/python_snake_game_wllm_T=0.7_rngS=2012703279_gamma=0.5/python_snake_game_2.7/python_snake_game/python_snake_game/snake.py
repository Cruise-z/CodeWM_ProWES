"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake consists of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = self._direction

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the positions of all segments based on the current direction.
        """
        # Update direction to next direction
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position to the beginning of segments list
        self._segments.insert(0, new_head)
        
        # Remove the tail segment (unless we're growing)
        self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food, extending its length.
        """
        # Get the position of the tail segment
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._next_direction = direction

    def check_collision(self, other_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any of the given positions.
        
        Args:
            other_positions: List of (x, y) positions to check against
            
        Returns:
            True if collision occurred, False otherwise
        """
        head = self.head
        return head in other_positions

    def check_self_collision(self) -> bool:
        """
        Check if the snake's head collides with any of its own segments.
        
        Returns:
            True if collision occurred, False otherwise
        """
        head = self.head
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self._segments):
            if i > 0 and segment == head:
                return True
        return False

    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._segments = [initial_position]
        self._direction = (1, 0)
        self._next_direction = self._direction