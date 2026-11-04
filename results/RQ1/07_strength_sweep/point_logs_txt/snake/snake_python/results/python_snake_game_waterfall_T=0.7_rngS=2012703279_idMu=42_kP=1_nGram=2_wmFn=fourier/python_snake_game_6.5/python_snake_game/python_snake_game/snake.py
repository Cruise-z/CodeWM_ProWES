"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
from pygame import Vector2


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions:
    up, down, left, right. It grows when it eats food and can collide with itself.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10), 
                 initial_length: int = 3, 
                 direction: Tuple[int, int] = (1, 0)):
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
            initial_length: The initial length of the snake.
            direction: The initial movement direction (dx, dy).
        """
        self._segments: List[Tuple[int, int]] = []
        self._direction = Vector2(direction)
        self._growth_pending = 0
        
        # Initialize snake body segments
        for i in range(initial_length):
            self._segments.append(
                (initial_position[0] - i * direction[0], 
                 initial_position[1] - i * direction[1])
            )
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head.
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all snake segment positions.
        
        Returns:
            A list of (x, y) coordinates for each segment.
        """
        return self._segments.copy()
    
    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current movement direction of the snake.
        
        Returns:
            The (dx, dy) direction vector.
        """
        return (int(self._direction.x), int(self._direction.y))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves forward and the tail segment is removed unless
        there's pending growth from eating food.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        new_head = (head_x + int(self._direction.x), head_y + int(self._direction.y))
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The actual growth happens on the next move operation.
        """
        self._growth_pending += 1
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction as (dx, dy).
            
        Note:
            The direction cannot be directly opposite to the current direction
            (i.e., (1, 0) cannot become (-1, 0) and vice versa).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1 != self._direction.x or 
            new_direction[1] * -1 != self._direction.y):
            self._direction = Vector2(new_direction)
    
    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its segments,
            False otherwise.
        """
        if len(self._segments) < 2:
            return False
            
        head = self.head
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self._segments):
            if i == 0:  # Skip head
                continue
            if segment == head:
                return True
        return False