"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to player input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)
        self._is_alive: bool = True

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all snake segments.
        
        Returns:
            List of (x, y) tuples representing each segment's position
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y) tuple
        """
        return self._segments[0]

    @property
    def is_alive(self) -> bool:
        """
        Check if the snake is still alive.
        
        Returns:
            True if the snake is alive, False otherwise
        """
        return self._is_alive

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the snake's direction.
        The head moves according to the direction, and each subsequent segment
        follows the previous one.
        """
        # Update direction to next direction (handles input buffering)
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food, adding a new segment to its body.
        The new segment is added at the current tail position.
        """
        if not self._segments:
            return
            
        # Get the position of the last segment (tail)
        tail_x, tail_y = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append((tail_x, tail_y))

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Prevents 180-degree turns (can't reverse directly into itself).
        
        Args:
            new_direction: New direction as (dx, dy) tuple where each value is -1, 0, or 1
        """
        # Prevent reversing into itself
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction

    def check_collision(self, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with boundaries or itself.
        
        Args:
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            True if collision occurred, False otherwise
        """
        if not self._segments:
            return False
            
        # Get head position
        head_x, head_y = self.head
        
        # Check boundary collision
        width, height = boundaries
        if (head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height):
            self._is_alive = False
            return True
            
        # Check self collision (skip head comparison)
        for segment in self._segments[1:]:
            if segment == self.head:
                self._is_alive = False
                return True
                
        return False

    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments = [initial_position]
        self._direction = (1, 0)
        self._next_direction = (1, 0)
        self._is_alive = True