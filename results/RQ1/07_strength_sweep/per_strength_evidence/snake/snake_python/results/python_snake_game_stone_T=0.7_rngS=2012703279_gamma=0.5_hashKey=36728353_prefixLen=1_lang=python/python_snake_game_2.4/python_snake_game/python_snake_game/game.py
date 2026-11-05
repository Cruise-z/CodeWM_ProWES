"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, and coordination between game entities.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the overall game flow and manages game entities."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the game with specified grid size and snake start position.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            initial_snake_position: The initial position of the snake's head
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._running = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the outcome of the game ("game_over" or "quit")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen_width = self._grid_size[0] * 20
        screen_height = self._grid_size[1] * 20
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Initial food placement
        self._food.generate_food(self._snake.get_body())
        
        # Game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
                    
            # Update game state
            self._update()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(10)
            
        # Clean up
        pygame.quit()
        return "quit" if not self._running else "game_over"
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
            
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_size
        )
        
        # Handle food collision
        if collision_result['snake_food_collision']:
            self._snake.grow()
            self._food.generate_food(self._snake.get_body())
            
        # Handle game over conditions
        if Collision.check_game_over(self._snake, self._food, self._grid_size):
            self._running = False
            
    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
            
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0] * 20, food_pos[1] * 20, 20, 20)
        )
        
        # Update display
        pygame.display.flip()