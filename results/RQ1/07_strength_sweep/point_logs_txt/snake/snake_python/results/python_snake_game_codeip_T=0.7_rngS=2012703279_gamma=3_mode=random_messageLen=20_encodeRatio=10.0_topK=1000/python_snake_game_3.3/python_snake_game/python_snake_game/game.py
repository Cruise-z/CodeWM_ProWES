"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(
        self,
        grid_width: int = 20,
        grid_height: int = 15,
        cell_size: int = 30,
        initial_speed: int = 100
    ):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_speed: Initial game speed in milliseconds per move.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                        
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(1000 // self._speed)
            
        # Clean up
        pygame.quit()
        
        return "Game completed" if not self._game_over else "Game over"
        
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions with boundaries
        if self._collision.check_collision_with_boundaries(
            self._snake, 
            self._grid_width, 
            self._grid_height
        ):
            self._game_over = True
            return
            
        # Check for collisions with self
        if self._collision.check_collision_with_self(self._snake):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
            
            # Increase speed slightly with each food eaten
            self._speed = max(50, self._initial_speed - (self._score // 50) * 5)
            
    def _draw(self, screen) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Clear screen
        screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            x, y = segment
            rect = pygame.Rect(
                x * self._cell_size,
                y * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake
            
        # Draw food
        food_pos = self._food.get_position()
        x, y = food_pos
        rect = pygame.Rect(
            x * self._cell_size,
            y * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), rect)  # Red food
        
        # Update display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over