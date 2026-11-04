"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from enum import Enum


class Direction(Enum):
    """Enumeration of possible snake directions."""
    UP = (0, -1)
    DOWN = (0, 1)
    LEFT = (-1, 0)
    RIGHT = (1, 0)


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in a specified direction.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
                              The first element is the head of the snake.
        """
        self._body = initial_position[:]
        self._direction = Direction.RIGHT
        self._growing = False
    
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment of the snake's body.
        """
        return self._body[:]
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        is removed unless the snake is growing.
        """
        if not self._body:
            return
            
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction.value
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail if not growing
        if not self._growing:
            self._body.pop()
        else:
            # Reset growing flag after growth
            self._growing = False
    
    def change_direction(self, new_direction: Direction) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction to set for the snake.
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (new_direction.value[0] * -1, new_direction.value[1] * -1) != self._direction.value:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will not remove its tail segment on the next move,
        effectively increasing its length.
        """
        self._growing = True
    
    def get_collision_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions where the snake could collide with itself.
        
        Returns:
            List of (x, y) tuples representing positions that would cause collision.
        """
        # Exclude the head from self-collision checks since it's always moving
        return self._body[1:]