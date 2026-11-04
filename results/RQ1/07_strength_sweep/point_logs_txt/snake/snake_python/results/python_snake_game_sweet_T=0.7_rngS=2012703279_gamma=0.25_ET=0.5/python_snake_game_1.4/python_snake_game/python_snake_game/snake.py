"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and has methods to check its current state.
    """

    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the snake's segments by adding a new head segment
        at the current head position plus the direction vector, and removes
        the tail segment to simulate movement.
        """
        if not self._segments:
            return
            
        # Get current head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        
        # Calculate new head position
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._segments.insert(0, new_head)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method is called when the snake eats food. It adds a new segment
        at the current tail position, effectively increasing the snake's length.
        """
        if not self._segments:
            return
            
        # Get current tail position
        tail_x, tail_y = self._segments[-1]
        
        # Add new segment at tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            A tuple representing the x and y coordinates of the head.
        """
        if not self._segments:
            return (0, 0)
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position (x, y).
        """
        return self._segments.copy()
        
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: A tuple representing the x and y coordinates to check.
            
        Returns:
            True if the position collides with the snake, False otherwise.
        """
        return position in self._segments
        
    def is_self_colliding(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        if len(self._segments) < 2:
            return False
        head = self._segments[0]
        return head in self._segments[1:]