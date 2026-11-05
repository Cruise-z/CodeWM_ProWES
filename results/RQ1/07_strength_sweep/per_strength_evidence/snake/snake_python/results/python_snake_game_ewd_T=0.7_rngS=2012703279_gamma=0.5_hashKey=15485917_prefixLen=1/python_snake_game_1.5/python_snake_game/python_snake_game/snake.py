"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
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
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)
        self._is_alive = True

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            A list of tuples representing the (x, y) positions of each segment
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            A tuple representing the (x, y) position of the snake's head
        """
        return self._segments[0]

    @property
    def is_alive(self) -> bool:
        """
        Check if the snake is alive.
        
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
        # Update direction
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
        
        The snake grows when it eats food. This method adds a new segment
        at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction

    def check_collision(self, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            boundaries: A tuple (width, height) representing the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check boundary collisions
        head_x, head_y = self.head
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