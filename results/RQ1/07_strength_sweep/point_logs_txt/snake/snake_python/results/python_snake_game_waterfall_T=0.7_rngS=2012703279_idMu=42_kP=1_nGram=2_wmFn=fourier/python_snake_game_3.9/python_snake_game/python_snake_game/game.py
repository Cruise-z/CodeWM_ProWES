"""
Game orchestration module for the Snake Game.

This module implements the main game loop and orchestrates the interactions
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from pygame import Vector2

from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, controls the game loop, and coordinates
    between different game components like snake movement, food generation,
    and collision detection.
    """
    
    def __init__(self, 
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_snake_position: Tuple[int, int] = (10, 10),
                 initial_direction: Tuple[int, int] = (1, 0),
                 game_speed: int = 10) -> None:
        """
        Initialize the Game with configurable parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
            initial_snake_position: Starting position of the snake (x, y).
            initial_direction: Initial movement direction of the snake (dx, dy).
            game_speed: Speed of the game loop (frames per second).
        """
        self._grid_size = grid_size
        self._game_speed = game_speed
        
        # Initialize game components
        self._snake = Snake(initial_position=initial_snake_position,
                           initial_direction=initial_direction)
        self._food = Food(grid_size=grid_size)
        self._collision = Collision(grid_size=grid_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score.
        """
        return self._score
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        width = self._grid_size[0] * cell_size
        height = self._grid_size[1] * cell_size
        screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Snake Game")
        
        # Set up clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_state()
            
            # Render the game
            self._render(screen, cell_size)
            
            # Control game speed
            clock.tick(self._game_speed)
        
        # Clean up
        pygame.quit()
        
        return "game_over"
    
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food collection,
        and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Increase score
            self._score += 1
            # Generate new food
            self._food.generate_food(self._snake.segments)
        
        # Check for collisions
        if (self._collision.check_collision(self._snake, self._food) or
            self._collision.check_boundary_collision(self._snake)):
            self._game_over = True
    
    def _render(self, screen, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Clear screen
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                pygame.Rect(
                    segment.x * cell_size,
                    segment.y * cell_size,
                    cell_size,
                    cell_size
                )
            )
        
        # Draw food
        food_pos = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),
            pygame.Rect(
                food_pos.x * cell_size,
                food_pos.y * cell_size,
                cell_size,
                cell_size
            )
        )
        
        # Update display
        pygame.display.flip()