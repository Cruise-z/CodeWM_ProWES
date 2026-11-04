"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the Snake game lifecycle.
    
    This class manages the game state, including the snake, food,
    and collision detection. It handles the game loop and user input.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), cell_size: int = 20):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
            cell_size: The size of each cell in pixels.
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_size[0] * cell_size, grid_size[1] * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        pygame.quit()
        return "Game ended successfully" if running else "Game interrupted"

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code.
        """
        # Map key codes to direction changes
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        if key in key_directions:
            self._snake.change_direction(key_directions[key])

    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions with food
        if self._collision.check_collision(
            self._snake.head, 
            [self._food.position]
        ):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Check for collisions with itself
        if self._collision.check_collision(
            self._snake.head,
            self._snake.body[1:]  # Exclude head from collision check
        ):
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()