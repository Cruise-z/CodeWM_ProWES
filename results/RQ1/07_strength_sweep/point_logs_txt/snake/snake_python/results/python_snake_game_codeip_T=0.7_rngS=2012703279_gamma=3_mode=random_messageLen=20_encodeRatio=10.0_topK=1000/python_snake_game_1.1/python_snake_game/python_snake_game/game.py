"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision
from .snake import Position


class Game:
    """Main game class that manages the game lifecycle and state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 initial_speed: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_speed: Initial speed of the snake (moves per second).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._initial_speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode((grid_width * 20, grid_height * 20))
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
            self._clock.tick(self._speed)
        
        pygame.quit()
        return "Game Over" if self._game_over else None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code.
        """
        if key == pygame.K_UP:
            self._snake.change_direction(0, -1)
        elif key == pygame.K_DOWN:
            self._snake.change_direction(0, 1)
        elif key == pygame.K_LEFT:
            self._snake.change_direction(-1, 0)
        elif key == pygame.K_RIGHT:
            self._snake.change_direction(1, 0)
    
    def _update(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food, 
                                          self._grid_width, self._grid_height):
            self._game_over = True
            return
        
        # Check if food is eaten
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
            # Increase speed slightly with each food eaten
            self._speed = min(self._initial_speed + self._score // 3, 20)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(self._screen, (0, 255, 0), 
                           (segment.x * 20, segment.y * 20, 20, 20))
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(self._screen, (255, 0, 0), 
                       (food_pos.x * 20, food_pos.y * 20, 20, 20))
        
        # Update display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current game score.
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over