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
                 grid_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and grid size.
        
        Args:
            screen_width: The width of the game screen (default: 800)
            screen_height: The height of the game screen (default: 600)
            grid_size: The size of the grid cells (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, grid_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Clock for controlling frame rate
        self._clock = pygame.time.Clock()
        
        # Game speed (frames per second)
        self._fps = 10
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the result of the game ("game_over" or "quit")
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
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
            self._draw_game()
            
            # Control game speed
            self._clock.tick(self._fps)
        
        return "game_over" if self._game_over else "quit"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = Collision.check_collision(
            self._snake.get_body(),
            self._food.get_position(),
            self._screen_width,
            self._screen_height,
            self._grid_size
        )
        
        # Handle collisions
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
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
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._grid_size, self._grid_size)
        )
        
        # Update display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset(
            initial_position=(self._screen_width // 2, self._screen_height // 2)
        )
        self._food.reset(self._screen_width, self._screen_height, self._grid_size)
        self._game_over = False
        self._score = 0
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over