"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 cell_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and cell size.
        
        Args:
            screen_width: The width of the game screen in pixels (default: 800)
            screen_height: The height of the game screen in pixels (default: 600)
            cell_size: The size of each grid cell in pixels (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Clock for controlling game speed
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.get_body())
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            snake_head = self._snake.get_head()
            
            # Check collision with walls
            if Collision.check_collision_with_walls(
                snake_head, 
                self._screen_width, 
                self._screen_height, 
                self._cell_size
            ):
                self._game_over = True
                break
            
            # Check collision with self
            if Collision.check_collision_with_self(self._snake.get_body()):
                self._game_over = True
                break
            
            # Check collision with food
            if Collision.check_collision_with_food(
                snake_head, 
                self._food.get_position()
            ):
                # Grow the snake
                self._snake.grow()
                
                # Increase score
                self._score += 10
                
                # Generate new food
                self._food.generate_food(self._snake.get_body())
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up and return result
        pygame.display.quit()
        return "game_over" if self._game_over else "quit"
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_body():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._cell_size, self._cell_size)
        )
        
        # Update display
        pygame.display.flip()