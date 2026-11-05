"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = None
        self._clock = None
        self._snake = Snake()
        self._food = Food(screen_width, screen_height)
        self._score = 0
        self._game_running = False
        self._font = None
        
    def _initialize_pygame(self) -> None:
        """Initialize Pygame components."""
        pygame.init()
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        self._font = pygame.font.Font(None, 36)
        
    def _handle_events(self) -> None:
        """Handle Pygame events including user input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
                    
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_positions = self._snake.position
        food_position = self._food.position
        
        # Check wall collision
        if Collision.check_wall_collision(
            self._snake.head_position, 
            self._screen_width, 
            self._screen_height
        ):
            self._game_running = False
            return
            
        # Check self collision
        if self._snake.is_self_colliding():
            self._game_running = False
            return
            
        # Check food collision
        if Collision.check_snake_collision(snake_positions, food_position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
    def _draw_game(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.position:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
            
        # Draw food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
        )
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self._initialize_pygame()
        self._game_running = True
        
        while self._game_running:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(10)  # Control game speed
            
        pygame.quit()
        return "game_over" if self._game_running else "quit"