"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision
from .snake import Position


class Game:
    """Main game class that orchestrates the snake game lifecycle."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._running = False
        self._score = 0
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction(0, -1)
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction(0, 1)
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction(-1, 0)
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction(1, 0)
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "Game completed"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        self_collision, boundary_collision = self._collision.check_collision(
            self._snake, self._food
        )
        
        # Check if snake ate food
        if self._snake.head == self._food.position:
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Check for game over conditions
        if self_collision or boundary_collision:
            self._running = False
    
    def _draw(self, screen, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (segment.x * cell_size, segment.y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_pos = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_pos.x * cell_size, food_pos.y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score.
        """
        return self._score
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset()
        self._score = 0
        self._running = False